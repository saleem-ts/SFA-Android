package com.product.sfa.utils.volley;

import com.product.sfa.login.LoginSharedPref;

/**m
 * Created by Ecosoft Solutions on 14,July,2020
 **/
public class Constants {

    public static final String JSON_ARRAY_RESULT = "result";
    public static final String JSON_NO_DATA = "NoData";
    public static final String JSON_ARRAY_JOB = "JobHeader";
    public static final String JSON_ARRAY_JOBDETAIL = "JobDetails";
    public static final String JSON_ARRAY_ITEM = "ItemData";
    public static final String JSON_ARRAY_SER_CHARGE = "FSCData";
    public static final String JSON_ARRAY_SERIAL = "BookDetail";
    public static final String JSON_ARRAY_SERIAL_LEAF = "LeafDetail";
    public static final String JSON_ARRAY_ITEM_DETAIL = "ItemDetail";
    public static final String JSON_ARRAY_BATCH = "BatchSerial";
    public static final String JSON_ARRAY_LODIN_LD_BATCH = "BatchSerial";
    public static final String JSON_ARRAY_BATCH_DETAIL = "BatchDetail";
    public static final String JSON_ARRAY_BATCH_DETAIL_VAN = "VanToVanBatch";
    public static final String JSON_PRD_ITEM_DETAIL = "FOCListDetails";
    public static final String JSON_PRD_SCHEDULE_RTN_DETAIL = "BatchSerial";
    public static final String JSON_ITEM_DETAIL = "RequestDetail";
    public static final String JSON_BATCH_DETAIL = "RequestBatch";
    public static final String JSON_FOCPRD_DETAIL = "FOCListDetail";
    public static final String JSON_ARRAY_DISPATCH_BATCH = "DispatchBatch";
    public static final String JSON_BATCH_DETAILS = "BatchDetails";
    public static final String JSON_ARRAY_BATCH_SERIAL = "BatchSerial";
    public static final String JSON_ARRAY_DISPATCH_DETAIL = "DispatchDetail";
    public static final String JSON_ARRAY_COUPONDETAIL = "DetailList";

    public static final String JSON_ARRAY_LEAFDETAIL = "leafDetail";
    public static final String JSON_ARRAY_BOTTLEDETAIL = "BottleDetail";
    public static final String JSON_ARRAY_BATCH_SERIAL_DETIAL = "TransferBatchDetail";
    public static final String JSON_DETAIL = "details";
    public static final String JSON_ARRAY_BATCHLIST = "BatchList";
    public static final String JSON_ARRAY_ORDER_DETAIL = "OrderDetail";
    //TransactionSequence PHP Constants
    public static final String transactionsequencePHP = "p_offline_SelRouteSeq.php";
    public static final String transactionsequenceTag = "transactionsequence";
    public static final String[] transactionsequenceRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] transactionsequenceJson = new String[]{
            "InvSeq",
            "OrdSeq",
            "ARSeq",
            "AdvSeq",
            "AltInvSeq",
            "AltInvYear",
            "VanToVanSeq",
            "ServiceReqSeq",
            "RtnSeq",
            "PriceChangeSeq",
            "OpnBadrtnSeq",
            "rot_transferSeq",
            "SalesRtnSeq",
            "SurveySeq"
    };

    //TransactionSequence PHP Constants
    public static final String RoutePrinterPHP = "p_user_SelRoutePrinter.php";
    public static final String RoutePrinterTag = "RoutePrinter";
    public static final String[] RoutePrinterRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] RoutePrinterJson = new String[]{
            "rpr_ID",
            "MacID",
            "PrinterType",
            "PrinterModel"
    };
    /// Reject LoadIn Php Constants
    public static final String InsloadInRejectPHP = "p_InsloadInReject.php";
    public static final String InsloadInRejectTag = "InsloadInReject";
    public static final String[] InsloadInRejectRequestKeys = new String[]{
            "lih_ID",
            "lih_Rejection_Reason",
            "datakey"
    };
    public static final String[] InsloadInRejectJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// Insert LoadIn Php Constants
    public static final String InsLoadInPHP = "p_user_InsloadIn.php";
    public static final String InsLoadInTag = "InsLoadIn";
    public static final String[] InsLoadInRequestKeys = new String[]{
            "lih_ID",
            "XMLData",
            "emp_ID",
            "Status",
            "rot_ID",
            "udp_ID",
            "Signature",
            "Remarks",
            "XMLBatchData",
            "lih_GeoCode",
            "datakey"
    };
    public static final String[] InsLoadInJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// Insert VanStock Php Constants
    public static final String InsVanStockPHP = "p_user_InsVanStock.php";
    public static final String InsVanStockTag = "InsVanStock";
    public static final String[] InsVanStockRequestKeys = new String[]{
            "vsn_udpID",
            "XMLdata",
            "vsn_rotID",
            "datakey",
            "XMLBatchData",
            "CompanyCode"
    };
    public static final String[] InsVanStockJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //Start Day PHP Constants
    public static final String startDayBeforePHP = "p_user_beforeStartDay.php";
    public static final String startDayBeforeTag = "startEndDayBefore";
    public static final String[] startDayBeforeRequestKeys = new String[]{
            "usr_ID",
            "rot_ID",
            "pass",
            "appVersion",
            "xmlData",
            "Geo_Code",
            "udp_StartOdoMeter",
            "datakey",
            "rot_DeviceID"
    };
    public static final String[] startDayBeforeJson = new String[]{
            "ResID",
            "Title",
            "Descr",
            "ArTitle",
            "ArDescr",
            "DeviceID",
            "Mode"//6
    };
    //Start Day PHP Constants
    public static final String startDayPHP = "p_user_StartDay.php";
    public static final String startDayTag = "startEndDay";
    public static final String[] startDayRequestKeys = new String[]{
            "usr_ID",
            "rot_ID",
            "pass",
            "appVersion",
            "xmlData",
            "Geo_Code",
            "udp_StartOdoMeter",
            "Helper1ID",
            "Helper2ID",
            "VehicleID",
            "datakey",
            "rot_DeviceID",
            "CompanyCode",
            "deviceinfo"
    };
    public static final String[] startDayJson = new String[]{
            "ResID",
            "Title",
            "Descr",
            "Date",
            "Time",
            "ArabicDescr",
            "DeviceID"
    };
    //Route items PHP Constants
    public static final String routeItemsPHP = "p_offline_RouteItems.php";
    public static final String routeItemsTag = "routeItems";
    public static final String[] routeItemsRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] routeItemsJson = new String[]{
            "prd_ID",
            "prd_Name",
            "prd_UPC",
            "prd_cat_ID",
            "prd_sct_ID",
            "prd_brd_ID",
            "prd_Code",
            "prd_ItemLongDesc",
            "rop_SortID",
            "prd_CasePrice",
            "prd_PiecePrice",
            "prd_NameArabic",
            "prd_ArabicItemLongDesc",
            "EnableOrderHold",
            "EnableSalesHold",
            "EnableReturnHold"
    };

    //Route items UOM PHP Constants
    public static final String routeItemsUOMPHP = "p_offline_RouteItems_UOM.php";
    public static final String routeItemsUOMTag = "routeItemsUOM";
    public static final String[] routeItemsUOMRequestKeys = new String[]{
            "rotID",
            //"PageNo",
            "datakey"
    };
    public static final String[] routeItemsUOMJson = new String[]{
    };

    //Route items UOM PHP Constants
    public static final String routeItemsSelUOMPHP = "p_offline_SelRouteItemUOMTest.php";//"p_offline_SelRouteItemUOM.php";p_offline_SelRouteItemUOMTest.php
    public static final String routeItemsSelUOMTag = "routeItemsSelUOM";
    public static final String[] routeItemsSelUOMRequestKeys = new String[]{
            "rotID",
            "PageNo",
            "datakey"
    };
    public static final String[] routeItemsSelUOMJson = new String[]{
            "rop_prd_ID",
            "pru_uom_ID",
            "pru_Price",
            "pru_IsDefault",
            "pru_UPC",
            "prd_Code",
            "prd_ItemLongDesc",
            "pru_ReturnPrice",
            "prd_Chargable"
    };
    //items UOM PHP Constants
    public static final String itemsUOMPHP = "p_offline_SelUOM.php";
    public static final String itemsUOMTag = "itemsUOM";
    public static final String[] itemsUOMRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] itemsUOMJson = new String[]{
            "uom_ID",
            "uom_Name",
            "uom_ArabicName"
    };

    //Category PHP Constants
    public static final String categoryPHP = "p_offline_Cats.php";
    public static final String categoryTag = "category";
    public static final String[] categoryRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] categoryJson = new String[]{
            "cat_ID",
            "cat_Code",
            "cat_Name",
            "cat_NameArabic"
    };
    //sub category PHP Constants
    public static final String subCategoryPHP = "p_offline_SubCats.php";
    public static final String subCategoryTag = "subCategory";
    public static final String[] subCategoryRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] subCategoryJson = new String[]{
            "sct_ID",
            "sct_Name",
            "sct_Code",
            "sct_cat_ID",
            "sct_NameArabic"
    };
    //customer item PHP Constants
    public static final String customerItemPHP = "p_offline_CusItems.php";
    public static final String customerItemTag = "customerItem";
    public static final String[] customerItemRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] customerItemJson = new String[]{
            "prd_ID",
            "rcs_cus_ID",
            "pld_CasePrice",
            "pld_PiecePrice",
            "pld_VATPerc"
    };
    //customer item UOM PHP Constants
    public static final String customerItemUOMPHP = "p_offline_CusItems_UOM.php";
    public static final String customerItemUOMTag = "customerItemUOM";
    public static final String[] customerItemUOMRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] customerItemUOMJson = new String[]{
            "prd_ID",
            "rcs_cus_ID",
            "pld_uom_ID",
            "pld_Price",
            "pld_ReturnPrice",
            "prh_PayMode"
    };

    //Suggested load req PHP Constants
    public static final String suggestedLoadReqPHP = "p_user_SelSuggestedLoadReq.php";
    public static final String suggestedLoadReqTag = "SuggestedLoadReq";
    public static final String[] suggestedLoadReqRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] suggestedLoadReqJson = new String[]{
//            "prd_ID",
//            "HQty",
//            "LQty",
//            "HUom",
//            "LUom",
//            "totPiece"
            "ProductCode",
            "Qty",
            "prd_ID",
            "prd_Name",
            "ForecastedDate",
            "CreateDate",
            "CustomerCode",
            "cus_ID",
            "cus_Name",
            "RouteCode",
            "rot_ID",
            "rot_Name"
    };

    //Suggested order req PHP Constants
    public static final String suggestedOrReqPHP = "p_user_SelSuggestedOrders.php";
    public static final String suggestedOrReqTag = "SuggestedOrReq";
    public static final String[] suggestedOrReqRequestKeys = new String[]{
            "rotID",
            "cusID",
            "datakey"
    };
    public static final String[] suggestedOrReqJson = new String[]{
//            "itm_ID",
//            "cus_ID",
//            "HQty",
//            "LQty",
//            "HUom",
//            "LUom",
//            "totPiece"

            "ProductCode",
            "Qty",
            "prd_ID",
            "prd_Name",
            "ForecastedDate",
            "CreateDate",
            "CustomerCode",
            "cus_ID",
            "cus_Name",
            "RouteCode",
            "rot_ID",
            "rot_Name"
    };


    //Suggested sales  PHP Constants
    public static final String suggestedSalesReqPHP = "p_user_SelSuggestedSales.php";
    public static final String suggestedSalesReqTag = "SuggestedOrReq";
    public static final String[] suggestedSalesReqRequestKeys = new String[]{
            "rotID",
            "cusID",
            "datakey"
    };
    public static final String[] suggestedSalesReqJson = new String[]{
//            "itm_ID",
//            "cus_ID",
//            "HQty",
//            "LQty",
//            "HUom",
//            "LUom",
//            "totPiece"

            "ProductCode",
            "Qty",
            "prd_ID",
            "prd_Name",
            "ForecastedDate",
            "CreateDate",
            "CustomerCode",
            "cus_ID",
            "cus_Name",
            "RouteCode",
            "rot_ID",
            "rot_Name"
    };

    public static final String delrouteCustomerPHP = "p_user_DelCustomer.php";
    public static final String delrouteCustomerTag = "delrouteCustomer";

    public static final String fsrouteCustomerPHP = "Master/SelectFSCustomerSettings";
    public static final String fsrouteCustomerTag = "SelectFSCustomerSettings";
    public static final String[] fsrouteCustomerKeys = new String[]{
            "rot_ID"
    };


    //Route Customer PHP Constants
    public static final String routeCustomerPHP = "p_offline_Customers.php";
    public static final String routeCustomerTag = "routeCustomer";
    public static final String[] routeCustomerRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };

    public static final String[] routeCustomerJson = new String[]{



    };


    ///Load In Home List Php Constants
    public static final String LoadInListPHP = "p_user_SelLoadIn.php";
    public static final String LoadInListTag = "LoadInList";
    public static final String[] LoadInListRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadInListJson = new String[]{
            "lih_TransID",
            "Time",
            "Date",
            "Status",
            "lih_ID"
    };
    /// LoadIn Detail Php Constants
    public static final String LoadInDetailPHP = "p_user_SelLoadInDetail.php";
    public static final String LoadInDetailTag = "LoadInDetail";
    public static final String[] LoadInDetailRequestKeys = new String[]{
            "lid_lih_ID",
            "query",
            "rotID",
            "datakey"
    };
    public static final String[] LoadInDetailJson = new String[]{
            "lid_prd_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "lid_ID",
            "EndStock_H_UOM",
            "lod_EndStock_H_Qty",
            "EndStock_L_UOM",
            "lod_EndStock_L_Qty",
            "Fresh_H_UOM",
            "lid_HigherQty",
            "Fresh_L_UOM",
            "lid_LowerQty",
            "Final_H_UOM",
            "Final_H_Qty",
            "Final_L_UOM",
            "Final_L_Qty",
            "Adj_H_UOM",
            "Adj_L_UOM",
            "lid_AdjHigherQty",
            "lid_AdjLowerQty",
            "LI_H_UOM",
            "LI_H_Qty",
            "LI_L_UOM",
            "LI_L_Qty",
            "prd_cat_ID",
            "prd_sct_ID"
    };

    // Verify Access by higher position User

    public static final String UserListPHP = "p_user_ApprEmps.php";
    public static final String UserListTag = "UserConfirm";
    public static final String[] UserListRequestKeys = new String[]{
            "rot_ID",
            "type",
            "datakey"
    };
    // Values for Type
//    Load In-	LI
//    Load Out-	LO
//    Load In Discrepancy-	LID
//    Load Out Not Delivered-	LON
//    Load Out Partially Delivered-	LOP
//    Load Out Rework-	LOR
//    Load Out Damage-	LOD
//    Load Out Wrong Entry-	LOW
//    Load Out Collection-	LOC
//    Settlement-	LOS

    public static final String[] UserListJson = new String[]{
            "emp_ID",
            "emp_Code",
            "emp_Name"
    };

    ///Verify Section User Php Constants
    public static final String VerifyUserPHP = "p_user_EmpAppr.php";
    public static final String VerifyUserTag = "VerifyUser";
    public static final String[] VerifyUserRequestKeys = new String[]{
            "emp_ID",
            "type",
            "rot_ID",
            "udp_ID",
            "user_Pass",
            "datakey",
            "usr_ID",
            "Company"
    };
    public static final String[] VerifyUserJson = new String[]{
            "ResID",
            "Title",
            "Descr",
            "ArTitle",
            "ArDescr"
    };
    ///Verify Section User Php Constants
    public static final String DriverListPHP = "p_user_Drivers.php";
    public static final String DriverListTag = "DriverList";
    public static final String[] DriverListRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] DriverListJson = new String[]{
            "drv_ID",
            "drv_Name"
    };
    //Customer Visit Start Exit PHP Constants
    public static final String customerStartExitPHP = "p_user_CusStartExit.php";
    public static final String customerStartExitTag = "customerStartExit";
    public static final String[] customerStartExitRequestKeys = new String[]{
            "cse_cus_ID",//1
            "cse_StartTime",//2
            "cse_EndTime",//3
            "CreatedBy",//4
            "CreatedDate",//5
            "cse_udp_ID",//6
            "cse_StartGeoCode",//7
            "cse_StartGeoCodeName",//8
            "cse_EndGeoCode",//9
            "cse_EndGeoCodeName",//10
            "cse_ID",//11
            "CreationMode",//12
            "cse_isTran",//13
            "cse_ntm_ID",//14
            "cse_SelectionType",//15
            "reasonID",//16
            "isSch",//17
            "isSch_reason_ID",//18
            "SelectionOverrideKey",//19
            "SelectionOverridePass",//20
            "OverrideSelectionType",//21
            "cse_Geolocaccuracy",//23
            "IsOutsideFence",//24
            "IsProductive",//25
            "datakey",//
            "CompanyCode"//
    };

    public static final String[] customerStartExitJson = new String[]{
            "cse_ID",
            "Title",
            "Descr"
    };
    // order insertion
    public static final String collectionInsertPHP = "p_InsOrderReq.php";
    public static final String collectionInsertTag = "collectionInsert";
    public static final String[] collectionInsertRequestKeys = new String[]{
            "cus_ID",
            "ord_OrderRemarks",
            "ord_rot_ID",
            "ord_usr_ID",
            "ord_Platform",
            "XMLdata",
            "CreatedDate",
            "ord_cse_ID",
            "GeoCode",
            "GeoCodeName",
            "CreationMode",
            "ord_udp_ID",
            "ord_AppOrderID",
            "ord_SubTotal",
            "ord_VAT",
            "ord_GrandTotal",
            "ord_ExpectedDelDate",
            "XMLdataQlftn",
            "XMLdataAssgn",
            "PayMode",
            "VoidMode",
            "VoidTime",
            "Void",
            "CreditAmntOverrideKey",
            "CreditAmntOverridePass",
            "CreditDayOverrideKey",
            "CreditDayOverridePass",
            "VoidOverrideKey",
            "VoidOverridePass",
            "VoidUser",
            "VoidPlatform",
            "Discount",
            "ord_SubTotal_WODiscount",
            "datakey",
            "ord_Type",
            "ord_Signature",
            "LPO_Number",
            "msa_id",
            "CompanyCode",
            "OverrideType",
            "XMLFGData",
            "XMLApprovalID"

    };
    public static final String[] collectionInsertJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    public static final String collectionUpdateInsertPHP = "Order/PostQuotationConfirmation";
    public static final String collectionUpdateInsertTag = "collectionUpdateInsert";
    public static final String[] collectionUpdateInsertRequestKeys = new String[]{
            "cus_ID",
            "ord_OrderRemarks",
            "ord_rot_ID",
            "ord_usr_ID",
            "ord_Platform",
            "XMLdata",
            "CreatedDate",
            "ord_cse_ID",
            "GeoCode",
            "GeoCodeName",
            "CreationMode",
            "ord_udp_ID",
            "ord_AppOrderID",
            "ord_SubTotal",
            "ord_VAT",
            "ord_GrandTotal",
            "ord_ExpectedDelDate",
            "XMLdataQlftn",
            "XMLdataAssgn",
            "PayMode",
            "VoidMode",
            "VoidTime",
            "Void",
            "CreditAmntOverrideKey",
            "CreditAmntOverridePass",
            "CreditDayOverrideKey",
            "CreditDayOverridePass",
            "VoidOverrideKey",
            "VoidOverridePass",
            "VoidUser",
            "VoidPlatform",
            "Discount",
            "ord_SubTotal_WODiscount",
            "datakey",
            "ord_Type",
            "Image"

    };
    public static final String[] collectionUpdateInsertJson = new String[]{
            "Res",
            "Title"
    };

    // Reason Php Constants
    public static final String reasonPHP = "p_offline_Reason.php";
    public static final String reasonTag = "reason";
    public static final String[] reasonRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] reasonJson = new String[]{
            "rsn_ID",
            "rsn_Name",
            "rsn_Type",
            "rsn_NameArabic"

    };

    // Return Items Php Constants
    public static final String returnItemsPHP = "ReturnItemBatch/SelectReturnwithBatch";
    public static final String returnItemsTag = "returnItems";
    public static final String[] returnItemsRequestKeys = new String[]{
            "rotID",
            "cusID",
            "Prd_Id",
            "PaymentType",
            "datakey"
    };
    public static final String[] returnItemsJson = new String[]{
            "sal_number",
            "sal_ID",
            "sld_itm_ID",
            "sld_HQty",
            "sld_PieceQty",
            "sal_cus_ID",
            //"ord_ID",
            "inv_InvoiceID",
           // "TotalQty",
            "sld_HigherUOM",
            "sld_LowerUOM",
            "sld_HigherPrice",
            "sld_LowerPrice",
            "ind_Discount",
            "ind_PieceDiscount",
            "BalanceAmount",
            "slq_prm_ID",
            "prt_Value",
            "sld_TransType",
            "CreatedDate"

    };
    //Recent Orders
    public static final String RecentOrdersPHP = "p_user_SelLastOrder.php";
    public static final String RecentOrdersTag = "RecentOrdersTag";
    public static final String[] RecentOrdersRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] RecentOrdersJson = new String[]{
            "ord_ID",
            "OrderID",
            "odd_itm_ID",
            "odd_HigherQty",
            "odd_HigherUOM",
            "odd_LowerQty",
            "odd_LowerUOM",
            "ord_cus_ID",
            "orderDate",
            "orderTime",
            "CreatedDate"
    };

    //Recent Order Delivery Header
    public static final String RecentOrderDeliveryHeaderPHP = "p_user_SelRecentOrders.php";
    public static final String RecentOrderDeliveryHeaderTag = "RecentOrderDeliveryHeaderTag";
    public static final String[] RecentOrderDeliveryHeaderRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] RecentOrderDeliveryHeaderJson = new String[]{
            "ord_ID",
            "OrderNo",
            "ord_cusID",
            "ord_Discount",
            "ord_SubTot_WODiscount",
            "ord_SubTotal",
            "ord_VAT",
            "ord_GrandTotal",
            "CreatedDate",
            "ord_PayMode",
            "CreatedTime",
            "CDate",
            "ord_LPO_Number",
            "ord_expDelDate"
    };

    //Recent Order Delivery Detail
    public static final String RecentOrderDeliveryDetailPHP = "p_user_SelRecentOrderDetail.php";
    public static final String RecentOrderDeliveryDetailTag = "RecentOrderDeliveryDetailTag";
    public static final String[] RecentOrderDeliveryDetailRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] RecentOrderDeliveryDetailJson = new String[]{
            //"orderdetail_ID",
            "OrderID",
            "HigherUOM",
            "LowerUOM",
            "HigherQty",
            "LowerQty",
            "itm_ID",
            "HigherPrice",
            "LowerPrice",
            //"odd_Price",
            //"VATPercent",
            "TotalQty",
            "VATAmount",
            "SubTotal",
            "Discount",
            "TransType",
            "Sold_H_UOM",
            "Sold_H_Qty",
            "Sold_L_UOM",
            "Sold_L_Qty",
            "Sale_H_UOM",
            "Sale_H_Qty",
            "Sale_L_UOM",
            "Sale_L_Qty",
            "VATPercent",
            "odd_DiscountPercentage",
            "PromoFlag",
            "Weighingitem"


    };

    public static final String salesInsertPHP = "p_InsSales.php";
    public static final String salesInsertTag = "salesInsert";
    public static final String[] salesInsertRequestKeys = new String[]{
            "sal_cus_ID",
            "sal_Remarks",
            "sal_rot_ID",
            "sal_usr_ID",
            "CreatedDate",
            "XMLdata",
            "sal_number",
            "sal_SubTotal",
            "sal_VAT",
            "sal_Platform",
            "sal_cse_ID",
            "sal_udp_ID",
            "CreationMode",
            "GeoCode",
            "GeoCodeName",
            "sal_SalesAmount",
            "sal_InvoiceAmount",
            "sal_GoodRtnAmount",
            "sal_BadRtnAmount",
            "sal_FreeGoodAmount",
            "sal_TotalPaidAmount",
            "inv_PayType",
            "sal_Signature",
            "XMLdataQlftn",
            "XMLdataAssgn",
            "inv_Discount",
            "inv_SubTotal_WO_Discount",
            "XMLdataBBK",
            "OrderID",
            "PayMode",
            "Reciept",
            "VoidMode",
            "VoidTime",
            "CreditAmntOverrideKey",
            "CreditAmntOverridePass",
            "CreditDayOverrideKey",
            "CreditDayOverridePass",
            "VoidOverrideKey",
            "VoidOverridePass",
            "Void",
            "VoidUser",
            "VoidPlatform",
            "AltInvNo",
            "XMLDataPrintStatus",
            "sal_FGSeperate",
            "DeliveryStatus",
            "rrh_ID",
            "Reciept2",
            "datakey",
            "msa_id",
            "LPONumber",
            "XMLDataPromoItems",
            "XMLBatchData",
            "CompanyCode",
            "overrideType",
            "sal_BaseCurrency",
            "sal_ConversionFactor",
            "sal_PaymentCurrency",
            "sal_PaidAmount",
            "SalesReturnType",
            "XMLFGData",
            "XMLCRData",
            "XMLSDData",
            "XMLRestrictedPromoData",
            "csh_ID",
            "DocType",
            "XMLDelStatus",
            "XMLApprovalID"
            //"XMLRestrictedPromoData"  //[prm_ID,rpd_csh_ID,rpd_cus_ID,Value]


    };
    public static final String[] salesInsertJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    // Promotion
    public static final String SelRestrictedPromoCheckPHP = "PromotionBatch/SelRestrictedPromoCheck";
    public static final String SelRestrictedPromoCheckTag = "SelRestrictedPromoCheck";
    public static final String[] SelRestrictedPromoCheckRequestKeys = new String[]{
            "cus_ID",
            "csh_ID",
            "PromoDetail"
            //"prm_ID",
            //"Value",

    };
    public static final String[] SelRestrictedPromoCheckJson = new String[]{
            "prm_ID",
            "Value"
    };

    //FOC
    public static final String FocPHP = "p_user_SelFreeGood.php";
    public static final String FocTag = "FocTag";
    public static final String[] FocRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] FocJson = new String[]{
            "cus_ID",
            "crf_prd_ID",
            "TotalQty"
    };
    //AR Collection Master PHP Constants
    public static final String arCollectionMasterPHP = "p_offline_SelAR.php";
    public static final String arCollectionMasterTag = "arCollectionMaster";
    public static final String[] arCollectionMasterRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] arCollectionMasterJson = new String[]{
            "inv_ID",
            "inv_InvoiceID",
            "Date",
            "inv_GrandTotal",
            "InvBal",
            "cus_ID",
            "ard_PDC_Amount",
            "DateSortColumn",
            "oid_InvoiceDueDate"
    };
    //Bank Master PHP Constants
    public static final String BankMasterPHP = "p_offline_Bank.php";
    public static final String BankMasterTag = "BankMaster";
    public static final String[] BankMasterRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] BankMasterJson = new String[]{
            "bnk_ID",
            "bnk_Name",
            "bnk_NameArabic"
    };
    //Bank Master PHP Constants
    public static final String insARCollectionPHP = "p_user_InsAR.php";
    public static final String insARCollectionTag = "insARCollectionTag";
    public static final String[] insARCollectionRequestKeys = new String[]{
            "cus_ID",
            "TotCollAmt",
            "TotBalAmt",
            "usr_ID",
            "CreatedDate",
            "GeoCode",
            "GeoCodeName",
            "cse_ID",
            "jsonValue",
            "payType",
            "bnk_ID",
            "ChequeNo",
            "ChequeDate",
            "Image",
            "CreationMode",
            "udp_ID",
            "remarks",
            "arh_Signature",
            "arh_AppArNumber",
            "PayMode",
            "Reciept",
            "VoidMode",
            "VoidTime",
            "Void",
            "VoidOverrideKey",
            "VoidOverridePass",
            "VoidUser",
            "VoidPlatform",
            "rotID",
            "XMLDataPrintStatus",
            "Reciept2",
            "datakey",
            "CompanyCode",
            "arh_BaseCurrency",
            "arh_PaymentCurrency",
            "arh_ConversionFactor",
            "arh_PaidAmount"



    };
    public static final String[] insARCollectionJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    // Order Settlement Php Constants
    public static final String OrderSettlementPHP = "p_user_SelSetOrder.php";
    public static final String OrderSettlementTag = "collectionSettlement";
    public static final String[] OrderSettlementRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] OrderSettlementJson = new String[]{
            "OrderID",
            "cus_Name",
            "CreatedDate",
            "inv_TotalAmount",
            "cus_NameArabic",
            "PayMode"

    };
    // Credit Invoice Settlement Php Constants
    public static final String creditInvoiceSettlementPHP = "p_user_SelSetCrInv.php";
    public static final String creditInvoiceSettlementTag = "creditInvoiceSettlement";
    public static final String[] creditInvoiceSettlementRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] creditInvoiceSettlementJson = new String[]{
            "inv_InvoiceID",
            "cus_Name",
            "CreatedDate",
            "inv_GrandTotal",
            "cus_NameArabic"

    };
    // Cash Invoice Settlement Php Constants
    public static final String cashInvoiceSettlementPHP = "p_user_SelSetCsInv.php";
    public static final String cashInvoiceSettlementTag = "cashInvoiceSettlement";
    public static final String[] cashInvoiceSettlementRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] cashInvoiceSettlementJson = new String[]{
            "inv_InvoiceID",
            "cus_Name",
            "CreatedDate",
            "inv_GrandTotal",
            "cus_NameArabic",
            "PayMode"

    };
    // Return Settlement Php Constants
    public static final String ReturnSettlementPHP = "p_user_SelSetRet.php";
    public static final String ReturnSettlementTag = "ReturnSettlement";
    public static final String[] ReturnSettlementRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] ReturnSettlementJson = new String[]{
            "sal_Number",
            "cus_Name",
            "CreatedDate",
            "sld_TransType",
            "cus_NameArabic"
    };
    //  Ar Settlement Php Constants
    public static final String arSettlementPHP = "p_user_SelSetAr.php";
    public static final String arSettlementTag = "arSettlement";
    public static final String[] arSettlementRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] arSettlementJson = new String[]{
            "arh_ARNumber",
            "cus_Name",
            "CreatedDate",
            "type",
            "bnk_Name",
            "arp_ChequeNo",
            "arp_ChequeDate",
            "arh_CollectedAmount",
            "cus_NameArabic",
            "bnk_NameArabic",
            "PayMode",
            "bnk_ID"
    };
    // Settlement Total Php Constants
    public static final String settlementTotalPHP = "p_user_SelSetTotal.php";
    public static final String settlementTotalTag = "settlementTotal";
    public static final String[] settlementTotalRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] settlementTotalJson = new String[]{
            "csInv",
            "csAr",
            "csTotal",
            "csAdp",
            "debitNote",
            "PreviousBal",
            "TotalSecurityDeposit",
            "csInvAmount"

    };
    // Ins Settlement  Php Constants
    public static final String insSettlementPHP = "p_user_InsSettlement.php";
    public static final String insSettlementTag = "insSettlement";
    public static final String[] insSettlementRequestKeys = new String[]{
            "cash",
            "arcash",
            "total",
            "udp_ID",
            "rot_ID",
            "usr_ID",
            "JsonValue",
            "datakey",
            "XMLPettyCashDesc",
            "SettlementStatus",
            "CouponLeafData",
            "CompanyCode",
            "CurrencyData"
    };
    public static final String[] insSettlementJson = new String[]{
            "Res",
            "Title",
            "Descr"

    };

    /// Insert LoadoutGood Php Constants
    public static final String InsLoadoutGoodPHP = "p_user_InsLOGoodRtn.php";
    public static final String InsLoadoutGoodTag = "InsLoadoutGood";
    public static final String[] InsLoadoutGoodRequestKeys = new String[]{
            "loh_usr_ID",
            "loh_udp_ID",
            "jsonValue",
            "rot_ID",
            "loh_Signature",
            "loh_Remarks",
            "datakey",
            "XMLBatchData",
            "CompanyCode",
            "loh_GeoCode",
            "loh_HeaderID"
    };
    public static final String[] InsLoadoutGoodJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// Insert LoadoutBad Php Constants
    public static final String InsLoadoutBadPHP = "p_user_InsLOBadRtn.php";
    public static final String InsLoadoutBadTag = "InsLoadoutBad";
    public static final String[] InsLoadoutBadRequestKeys = new String[]{
            "loh_usr_ID",
            "loh_udp_ID",
            "jsonValue",
            "loh_Signature",
            "loh_Remarks",
            "datakey",
            "XMLBatchData",
            "CompanyCode",
            "loh_GeoCode",
            "loh_HeaderID"
    };
    public static final String[] InsLoadoutBadJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    // ActionHistory LoadInHeader
    public static final String LoadInHistoryPHP = "p_user_SelAHLoadIn.php";
    public static final String LoadInHistoryTag = "LoadInHistory";
    public static final String[] LoadInHistoryRequestKeys = new String[]{
            "lih_rot_ID",
            "datakey"
    };
    public static final String[] LoadInHistoryJson = new String[]{
            "lih_ID",
            "lih_TransID",
            "Time",
            "Date",
            "Status"
    };
    // ActionHistory LoadOutGoodStock
    public static final String AhGoodStockPHP = "p_user_SelAHLODetailGS.php";
    public static final String AhGoodStockTag = "AhGoodStock";
    public static final String[] AhGoodStockRequestKeys = new String[]{
            "loh_udp_ID",
            "datakey"
    };
    public static final String[] AhGoodStockJson = new String[]{
            "lod_loh_ID",
            "lod_itm_ID",
            "item_name",
            "item_upc",
            "lod_CurrentStockCaseQty",
            "lod_CurrentStockPieceQty",
            "lod_OffloadCaseQty",
            "lod_OffloadPieceQty",
            "lod_AdjcaseQty",
            "lod_AdjPieceQty",
            "lod_BalanceCaseQty",
            "lod_BalancePieceQty"
    };
    // ActionHistory LoadOutBadStock
    public static final String AhBadStockPHP = "p_user_SelAHLODetailBS.php";
    public static final String AhBadStockTag = "AhBadStock";
    public static final String[] AhBadStockRequestKeys = new String[]{
            "loh_udp_ID",
            "datakey"
    };
    public static final String[] AhBadStockJson = new String[]{
            "lod_loh_ID",
            "lod_itm_ID",
            "item_name",
            "item_upc",
            "lod_CurrentStockCaseQty",
            "lod_CurrentStockPieceQty",
            "lod_OffloadCaseQty",
            "lod_OffloadPieceQty",
            "lod_AdjcaseQty",
            "lod_AdjPieceQty",
            "lod_BalanceCaseQty",
            "lod_BalancePieceQty"
    };
    // End DAY Php Constants
    public static final String endDayPHP = "p_user_EndDay.php";
    public static final String endDayTag = "endDay";
    public static final String[] endDayRequestKeys = new String[]{
            "ModifiedBy",
            "udp_ID",
            "rot_Pass",
            "Geo_code",
            "udp_EndOdoMeter",
            "datakey"
    };
    public static final String[] endDayJson = new String[]{
            "Title",
            "ResID",
            "Descr"

    };
    public static final String UploadDbAndLogPHP = "p_user_InsDBLog.php";
    public static final String UploadDbAndLogTag = "UploadDbAndLog";
    public static final String[] UploadDbAndLogRequestKeys = new String[]{
            "logfile",
            "database",
            "udp_ID",
            "datakey"
    };
    public static final String[] UploadDbAndLogJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //App Process Complete
    public static final String AppProcessCompletePHP = "p_user_UpdateIsAppProcessCmplt.php";
    public static final String AppProcessCompleteTag = "AppProcessComplete";
    public static final String[] AppProcessCompleteRequestKeys = new String[]{
            "rot_ID",
            "udp_ID",
            "IsAppProcessCmplt",
            "Password",
            "datakey"
    };
    public static final String[] AppProcessCompleteJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //App Process Complete
    public static final String AppProcessCompleteSettlementPHP = "p_user_UpdateIsAppProcessCmplt.php";
    public static final String AppProcessCompleteSettlementTag = "AppProcessCompleteSettlement";
    public static final String[] AppProcessCompleteSettlementRequestKeys = new String[]{
            "rot_ID",
            "udp_ID",
            "IsAppProcessCmplt",
            "Password",
            "datakey"
    };
    public static final String[] AppProcessCompleteSettlementJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //Recent Sales
    public static final String RecentSalesPHP = "p_user_SelLastSales.php";
    public static final String RecentSalesTag = "RecentSalesTag";
    public static final String[] RecentSalesRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] RecentSalesJson = new String[]{
            "sal_txn_ID",
            "sal_ID",
            "sal_cus_ID",
            "sld_itm_ID",
            "sld_HigherQty",
            "sld_HigherUOM",
            "sld_LowerQty",
            "sld_LowerUOM",
            "salesDate",
            "salesTime",
            "CreatedDate"
    };
    //Brand PHP Constants
    public static final String BrandPHP = "p_offline_Brand.php";
    public static final String BrandTag = "Brand";
    public static final String[] BrandRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] BrandJson = new String[]{
            "brd_ID",
            "brd_Name",
            "brd_Code",
            "brd_NameArabic",
            "brd_Image"
    };
    //Location PHP Constants
    public static final String ProductLocationPHP = "p_offline_SelCusInnerLoc.php";
    public static final String ProductLocationTag = "CustomerLocation";
    public static final String[] ProductLocationRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] ProductLocationJson = new String[]{
            "cil_ID",
            "rcs_cus_ID",
            "cil_LocName",
            "cil_IsMandatory",
            "cil_NameArabic"
    };

    // Promotion
    public static final String PromotionPHP = "p_user_SelCusPromo.php";
    public static final String PromotionTag = "Promotion";
    public static final String[] PromotionRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] PromotionJson = new String[]{
            "prm_ID",
            "rcp_rot_ID",
            "rcp_cus_ID",
            "prm_Number",
            "prm_Name",
            "prm_qlh_ID",
            "prm_ash_ID",
            "prm_prt_ID",
            "prm_RepeatRange",
            "rcp_FromDate",
            "rcp_EndDate",
            "prt_Value",
            "prm_ArabicName",
            "prm_ItemType",
            "prm_Eligibility",
            "prm_ApplicableOn",
            "prm_Restricted"
    };



    // PromoQualification
    public static final String PromoQualificationPHP = "p_user_SelQualItems.php";
    public static final String PromoQualificationTag = "PromoQualification";
    public static final String[] PromoQualificationRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] PromoQualificationJson = new String[]{
            "qlh_ID",
            "qld_prd_ID",
            "qlh_Name",
            "qlh_ArabicName",
            "qlh_Number"
    };
    // PromoAssignment
    public static final String PromoAssignmentPHP = "p_user_SelAssgnItems.php";
    public static final String PromoAssignmentTag = "PromoAssignment";
    public static final String[] PromoAssignmentRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] PromoAssignmentJson = new String[]{
            "ash_ID",
            "asd_ash_ID",
            "ash_Name",
            "ash_ArabicName",
            "ash_Number"
    };

    // PromoRange
    public static final String PromoRangePHP = "p_user_SelPromRange.php";
    public static final String PromoRangeTag = "PromoRange";
    public static final String[] PromoRangeRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] PromoRangeJson = new String[]{
            "prr_ID", //range id
            "prm_ID",  // promotion header id
            "prr_MinValue",
            "prr_MaxValue",
            "prr_Value",
            "prr_LimitValue"
    };
//
//    // SalesPromotionAssignmentItems
//    public static final String SalesPromoAssignItemPHP = "p_user_SelPromoAssignItem.php";
//    public static final String SalesPromoAssignItemTag = "SalesPromoAssignItem";
//    public static final String[] SalesPromoAssignItemRequestKeys = new String[]{
//            "rotID",
//            "cus_ID",
//            "datakey"
//    };
//    public static final String[] SalesPromoAssignItemJson = new String[]{
//            "sal_ID",
//            "sld_itm_ID",
//            "spa_prm_ID",
//            "spa_prd_ID",
//            "ElgQty"
//            //"spa_CaseQty" ,
//            //"spa_PieceQty"
//    };


    // SalesPromotionAssignmentItems
    public static final String SalesPromoAssignItemPHP = "PromotionBatch/SelPromoAssignItem";
    public static final String SalesPromoAssignItemTag = "SalesPromoAssignItem";
    public static final String[] SalesPromoAssignItemRequestKeys = new String[]{
            "rotID",
            "cus_ID"
//            "datakey"
    };
    public static final String[] SalesPromoAssignItemJson = new String[]{
            "spa_prd_ID",
            "ElgQty",
            "spi_QualifiedQty",
            "prd_IsBatchItem",
            "BatchSerial"
    };
    // SalesPromotionAssignmentItems
    public static final String SalesPromoAssignInvoicePHP = "PromotionBatch/SelInvoicePromotion";
    public static final String SalesPromoAssignInvoiceTag = "SelInvoicePromotion";
    public static final String[] SalesPromoAssignInvoiceRequestKeys = new String[]{
            "RotID",
            "CusID",
            "InvID"
    };
    public static final String[] SalesPromoAssignInvoiceJson = new String[]{
            "spa_prd_ID",
            "ElgQty",
            "spi_QualifiedQty",
            "prd_IsBatchItem",
            "BatchSerial"
    };



    //Insert Inventory PHP Constants
    public static final String InsertInventoryPHP = "p_user_InsInventory.php";
    public static final String InsertInventoryTag = "InsertInventory";
    public static final String[] InsertInventoryRequestKeys = new String[]{
            "inh_cus_ID",
            "inh_rot_ID",
            "inh_ucp_ID",
            "inh_cse_ID",
            "inh_AppNumber",
            "inh_Remarks",
            "CreatedBy",
            "XMLdata",
            "XMLdatas",
            "CreatedDate",
            "datakey",
            "Company"
    };
    public static final String[] InsertInventoryJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //Insert user tracking  PHP Constants
    public static final String InsertUserTrackingPHP = "p_InsUserTracking.php";
    public static final String InsertUserTrackingTag = "InsertUserTracking";
    public static final String[] InsertUserTrackingRequestKeys = new String[]{
            "XMLdata",
            "datakey"
    };
    public static final String[] InsertUserTrackingJson = new String[]{
            "Res",
            "Flag"
    };

    // UOM Master PHP Constants
    public static final String productUomMasterPHP = "p_user_SelUOM.php";
    public static final String productUomMasterTag = "productUomMaster";
    public static final String[] productUomMasterRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] productUomMasterJson = new String[]{
            "uom_Name",
            "uom_ID",
            "uom_ArabicName"
    };

    //Voiding phps

    // void Sales
    public static final String voidSalesReqPHP = "p_void_SalesReq.php";
    public static final String voidSalesReqTag = "voidSalesReq";
    public static final String[] voidSalesReqKeys = new String[]{
            "user_id",
            "udp_id",
            "sales_number",
            "VoidOverrideKey",
            "VoidOverridePass",
            "datakey"
    };
    public static final String[] voidSalesReqJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // void order req
    public static final String voidOrderReqPHP = "p_void_OrderReq.php";
    public static final String voidOrderReqTag = "voidOrderReq";
    public static final String[] voidOrderReqKeys = new String[]{
            "user_id",
            "udp_id",
            "ord_id",
            "VoidOverrideKey",
            "VoidOverridePass",
            "datakey"
    };
    public static final String[] voidOrderReqJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    // void order req
    public static final String voidDraftReqPHP = "DraftOrder/VoidDraft";
    public static final String voidDraftReqTag = "voidDraftReq";
    public static final String[] voidDraftReqKeys = new String[]{
            "ordid"
    };
    public static final String[] voidDraftReqJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // void AR
    public static final String voidARPHP = "p_void_AR.php";
    public static final String voidARTag = "voidAR";
    public static final String[] voidARKeys = new String[]{
            "user_id",
            "udp_id",
            "ar_id",
            "VoidOverrideKey",
            "VoidOverridePass",
            "datakey"
    };
    public static final String[] voidARJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    //KPI Load PHP Constants
    public static final String LoadCountPHP = "p_user_SelLICount.php";
    public static final String LoadCountTag = "LoadCountTag";
    public static final String[] LoadCountRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] LoadCountJson = new String[]{
            "LiNotProcessed",
            "LiCompleted",
            "LiPending",
            "LiCount",
            "LiRejected"
    };
    /// Insert LoadRequest Php Constants
    public static final String InsLoadRequestPHP = "p_user_InsLOR.php";
    public static final String InsLoadRequestTag = "InsLoadRequest";
    public static final String[] InsLoadRequestRequestKeys = new String[]{
            "lrh_Number",
            "lrh_usr_ID",
            "lrh_udp_ID",
            "xmlData",
            "lrh_rot_ID",
            "LoadReqDate",
            "Remarks",
            "datakey",
            "CompanyCode"
    };
    public static final String[] InsLoadRequestJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    // Notification Php Constants
    public static final String NotificationPHP = "p_user_SelRotNotifications.php";
    public static final String NotificationTag = "notification";
    public static final String NotificationCETag = "notificationExit";
    public static final String[] NotificationRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] NotificationJson = new String[]{
            "rnt_ID",
            "rnt_Header",
            "rnt_Desc",
            "rnt_ReadFlag",
            "rnt_rot_ID",
            "rnt_ReplyMessage",
            "rnt_ReplyUserID",
            "rnt_ReplyTime",
            "CreatedDate",
            "Status",
            "rnt_HeaderArabic",
            "rnt_DescArabic"
    };
    //Insertion Notification Php Constants
    public static final String InsNotificationPHP = "p_user_InsRotNotReply.php";
    public static final String InsNotificationTag = "insNotification";
    public static final String[] InsNotificationRequestKeys = new String[]{
            "rnt_ReplyMessage",
            "rnt_ReplyUserID",
            "rnt_ID",
            "datakey"
    };
    public static final String[] InsNotificationJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };
    //Read Notification Php Constants
    public static final String ReadNotificationPHP = "p_user_InsRotNotReadFlag.php";
    public static final String ReadNotificationTag = "ReadNotification";
    public static final String[] ReadNotificationRequestKeys = new String[]{
            "rnt_ID",
            "datakey"
    };
    public static final String[] ReadNotificationJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };
    //Routine CheckUp Php Constants
    public static final String RoutineCheckPHP = "p_user_SelRoutineCheck.php";
    public static final String RoutineCheckTag = "RoutineCheckUp";
    public static final String[] RoutineCheckRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] RoutineCheckJson = new String[]{
            "rtc_ID",
            "rtc_Name",
            "rtc_ArabicName"
    };
    //Ah LoadRequestHeader Constants
    public static final String AhLoadRequestHeaderPHP = "p_user_LodReqHeaderHistory.php";
    public static final String AhLoadRequestHeaderTag = "AhLoadRequestHeader";
    public static final String[] AhLoadRequestHeaderRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] AhLoadRequestHeaderJson = new String[]{
            "lrh_ID",
            "lrh_Number",
            "CreatedDate",
            "CreatedTime",
            "Flag"
    };
    //Ah LoadRequestDetail Constants
    public static final String AhLoadRequestDetailPHP = "p_user_SelLoReqDetailHistory.php";
    public static final String AhLoadRequestDetailTag = "AhLoadRequestDetail";
    public static final String[] AhLoadRequestDetailRequestKeys = new String[]{
            "lrd_lrh_ID",
            "Filter",
            "datakey"
    };
    public static final String[] AhLoadRequestDetailJson = new String[]{
            "prd_Name",
            "lrd_caseQty",
            "lrd_caseUom",
            "lrd_pieceQty",
            "lrd_pieceUom",
            "prd_NameArabic"
    };


    //KPI Targets PHP Constants
    public static final String TargetCountPHP = "p_user_SelUserPackagesSummary.php";
    public static final String TargetCountTag = "TargetCountTag";
    public static final String[] TargetCountRequestKeys = new String[]{
            "rtp_rot_ID",
            "datakey"
    };
    public static final String[] TargetCountJson = new String[]{
            "Month",
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount"
    };


    public static final String DailyTargetCountPHP = "p_user_SelUserPackagesDailyTarget.php";
    public static final String DailyTargetCountTag = "DailyTargetCountTag";
    public static final String[] DailyTargetCountRequestKeys = new String[]{
            "rtp_rot_ID",
            "datakey"
    };
    public static final String[] DailyTargetCountJson = new String[]{
            "rtp_Month",
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount"
    };

    //KPI Journey Plan Constants
    public static final String JourneyPlanPHP = "p_user_journeyPlan.php";
    public static final String JourneyPlanTag = "JourneyPlanTag";
    public static final String[] JourneyPlanTagRequestKeys = new String[]{
            "rot_ID",
            "date",
            "datakey"
    };
    public static final String[] JourneyPlanJson = new String[]{
            "cus_ID",
            "visit_seqNo"
    };

    //Insert Adv paymenet
    public static final String insAdvPaymentPHP = "p_user_InsAdvPayment.php";
    public static final String insAdvPaymentTag = "insAdvPayment";
    public static final String[] insAdvPaymentKeys = new String[]{
            "adp_Number",
            "adp_udp_ID",
            "adp_cse_ID",
            "adp_cus_ID",
            "adp_Amount",
            "adp_PaymentMode",
            "adp_bnk_ID",
            "adp_ChequeNo",
            "adp_ChequeDate",
            "adp_ChequeImage",
            "Void",
            "VoidUser",
            "VoidMode",
            "VoidPlatform",
            "CreatedDate",
            "PayMode",
            "Reciept",
            "VoidTime",
            "VoidOverrideKey",
            "VoidOverridePass",
            "adp_Signature",
            "adp_Remarks",
            "rotID",
            "datakey",
            "CompanyCode"
    };
    public static final String[] insAdvPaymentJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    // Settlment Status Payment
    public static final String SelLoadOutSettlementStatusPHP = "p_user_SelLoadOutSettlementStatus.php";
    public static final String SelLoadOutSettlementStatusTag = "SelLoadOutSettlementStatus";
    public static final String[] SelLoadOutSettlementStatusKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] SelLoadOutSettlementStatusJson = new String[]{
            "udp_SettlementStatus"

    };


    // Settlment Status Payment
    public static final String SelLoadOutSettlementStatusNewPHP = "p_user_SelLoadOutSettlementStatus.php";
    public static final String SelLoadOutSettlementStatusNewTag = "SelLoadOutSettlementStatusNew";
    public static final String[] SelLoadOutSettlementStatusNewKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] SelLoadOutSettlementStatusNewJson = new String[]{
            "udp_SettlementStatus"

    };

    // Settlment Status Payment
    public static final String SelupdateLoadOutStatusPHP = "p_updateLoadOutStatus.php";
    public static final String SelupdateLoadOutStatusTag = "SelupdateLoadOutStatus";
    public static final String[] SelupdateLoadOutStatusKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] SelupdateLoadOutStatusJson = new String[]{
            "Res",
            "Flag"

    };


    // void Adv Payment
    public static final String voidAdvPaymentPHP = "p_void_AdvPayment.php";
    public static final String voidAdvPaymentTag = "voidAdvPayment";
    public static final String[] voidAdvPaymentKeys = new String[]{
            "VoidUser",
            "adp_udp_ID",
            "adp_Number",
            "VoidOverrideKey",
            "VoidOverridePass",
            "datakey"
    };
    public static final String[] voidAdvPaymentJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    //  adv Payment Settlement Php Constants
    public static final String advPaymentSettlementPHP = "p_user_SelSetAdvPayment.php";
    public static final String advPaymentSettlementTag = "advPaymentSettlement";
    public static final String[] advPaymentSettlementRequestKeys = new String[]{
            "adp_udp_ID",
            "datakey"
    };
    public static final String[] advPaymentSettlementJson = new String[]{
            "adp_Number",
            "cus_Name",
            "CreatedDate",
            "type",
            "bnk_Name",
            "adp_ChequeNo",
            "adp_ChequeDate",
            "adp_Amount",
            "cus_NameArabic",
            "bnk_NameArabic",
            "PayMode",
            "bnk_ID"
    };

    //Last Visit Data PHP Constants
    public static final String LastVisitPHP = "p_user_SelLastVisitCount.php";
    public static final String LastVisitTag = "LastVisit";
    public static final String[] LastVisitRequestKeys = new String[]{
            "userID",
            "udpID",
            "cusID",
            "datakey"
    };
    public static final String[] LastVisitJson = new String[]{
            "InvoiceCount",
            "OrderCount",
            "AdvanceCount",
            "ARCount",
            "lastDate",
            "duration",
            "ItemWiseCount",
            "ItemWiseOrderCount",
            "InvoiceAmount",
            "OrderAmount",
            "AdvanceAmount",
            "ARAmount"
    };
    //Month Till Date Data PHP Constants
    public static final String MonthTillDatePHP = "p_user_SelMonthTillDate.php";
    public static final String MonthTillDateTag = "MonthTillDate";
    public static final String[] MonthTillDateRequestKeys = new String[]{
            "rotID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] MonthTillDateJson = new String[]{
            "InvoiceCount",
            "OrderCount",
            "AdvanceCount",
            "ARCount",
            "ItemWiseCount",
            "ItemWiseOrderCount",
            "InvoiceAmount",
            "OrderAmount",
            "AdvanceAmount",
            "ARAmount"
    };
    //Last 30 days Date Data PHP Constants
    public static final String LastThirtyDaysPHP = "p_user_SelMonthTillDate.php";
    public static final String LastThirtyDaysTag = "LastThirtyDays";
    public static final String[] LastThirtyDaysRequestKeys = new String[]{
            "rotID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] LastThirtyDaysJson = new String[]{
            "InvoiceCount",
            "OrderCount",
            "AdvanceCount",
            "ARCount",
            "ItemWiseCount",
            "ItemWiseOrderCount",
            "InvoiceAmount",
            "OrderAmount",
            "AdvanceAmount",
            "ARAmount"
    };


    //Auto update php
    public static final String autoUpdatePHP = "p_user_selVersionDetail.php";
    public static final String autoUpdateTag = "autoUpdate";
    public static final String[] autoUpdateRequestKeys = new String[]{
            "Type",
            "datakey",
            "rotId"
    };
    public static final String[] autoUpdateJson = new String[]{
            "ver_code",
            "ver_name",
            "url",
            "msg"
    };
    /// Insert LoadTransferGood Php Constants
    public static final String InsLoadTransferGoodPHP = "p_user_InsLodTransferDetail.php";
    public static final String InsLoadTransferGoodTag = "InsLoadTransferGood";
    public static final String[] InsLoadTransferGoodRequestKeys = new String[]{
            "lth_usr_ID",
            "lth_udp_ID",
            "lth_rot_ID",
            "lth_Type",
            "jsonValue",
            "lth_Signature",
            "lth_Remarks",
            "lth_ltr_ID",
            "XMLBatchData",
            "datakey",
            "CompanyCode",
            "HeaderID"
    };
    public static final String[] InsLoadTransferGoodJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// Insert LoadTransferGood Php Constants
    public static final String ApprovalLoadTransferGoodPHP = "LodTransReqApproval/PostLodtransRequestApproval";
    public static final String ApprovalLoadTransferGoodTag = "ApprovalLoadTransferGood";
    public static final String[] ApprovalLoadTransferGoodRequestKeys = new String[]{
            "usr_ID",
            "udp_ID",
            "rot_ID",
            "ReqID",
            "Type",
            "Signature",
            "Remarks",
            "JSONString",
            "CompanyCode",
            "BatchXml"
    };
    public static final String[] ApprovalLoadTransferGoodJson = new String[]{
            "Mode",
            "Status",
            "TransID",
            "RequestID",//3
            "CreatedDate"//4
    };
    /// Insert LoadTransferGood Php Constants
    public static final String GetLodtransRequestApprovalStatusPHP = "LodTransReqApproval/GetLodtransRequestApprovalStatus";
    public static final String GetLodtransRequestApprovalStatusTag = "ApprovalLoadTransferGood";
    public static final String[] GetLodtransRequestApprovalStatusRequestKeys = new String[]{
            "TransID",
            "userID"
    };
    public static final String[] GetLodtransRequestApprovalStatusJson = new String[]{
            "ApprovalStatus",
            "Products",
            "ReasonID"
    };


    ///PrevoiusLoadRequest Php Constants
    public static final String PreLoadRequestPHP = "p_user_SelPrevLodRequest.php";
    public static final String PreLoadRequestTag = "PreLoadRequest";
    public static final String[] PreLoadRequestRequestKeys = new String[]{
            "lrh_rot_ID",
            "datakey"
    };
    public static final String[] PreLoadRequestJson = new String[]{
//            "lrd_ID",
//            "lrd_lrh_ID",
//            "prd_Name",
//            "prd_ID",
//            "lrd_caseQty",
//            "lrd_pieceQty",
//            "LodReqDate",
//            "LodReqTime",
//            "lrh_Number",
//            "CreatedDate",
//            "prd_NameArabic"
            "lrd_ID",
            "lrd_lrh_ID",
            "prd_Name",
            "prd_ID",
            "lrd_HQty",
            "lrd_HUOM",
            "lrd_LQty",
            "lrd_LUOM",
            "LodReqDate",
            "LodReqTime",
            "lrh_Number",
            "CreatedDate",
            "prd_NameArabic"
    };
    ///PackageSummary Php Constants
    public static final String PackageSummaryPHP = "p_user_SelPackageWiseSumm.php";
    public static final String PackageSummaryTag = "PackageSummary";
    public static final String[] PackageSummaryRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] PackageSummaryJson = new String[]{
            "tph_Number",
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount",
            "itmCount",
            "AmountPerc",
            "QtyPerc",
            "RemQty",
            "RemAmount",
            "RemAmountPerc",
            "RemQtyPerc",
            "tph_ID"
    };
    ///Daily PackageSummary Php Constants
    public static final String DailyPackageSummaryPHP = "p_user_SelDailyPackageWiseSumm.php";
    public static final String DailyPackageSummaryTag = "DailyPackageSummary";
    public static final String[] DailyPackageSummaryRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] DailyPackageSummaryJson = new String[]{
            "tph_Number",
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount",
            "itmCount",
            "AmountPerc",
            "QtyPerc",
            "RemQty",
            "RemAmount",
            "RemAmountPerc",
            "RemQtyPerc",
            "tph_ID"
    };


    ///PackageSummary Php Constants
    public static final String MonthlyPackageSummaryHeadPHP = "p_user_selPackSummHeadMonth.php";
    public static final String MonthlyPackageSummaryHeadTag = "MonthlyPackageSummaryHead";
    public static final String[] MonthlyPackageSummaryHeadRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] MonthlyPackageSummaryHeadJson = new String[]{
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount",
            "itmCount",
            "AmountPerc",
            "QtyPerc",
            "RemQty",
            "RemAmount",
            "RemAmountPerc",
            "RemQtyPerc"
            //"tph_ID"

    };
    ///Daily PackageSummary Php Constants
    public static final String DailyPackageSummaryHeadPHP = "p_user_selPackSummHeadDaily.php";
    public static final String DailyPackageSummaryHeadTag = "DailyPackageSummaryHead";
    public static final String[] DailyPackageSummaryHeadRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] DailyPackageSummaryHeadJson = new String[]{
            "TargetQty",
            "TargetAmount",
            "AchievedQty",
            "AchievedAmount",
            //"itmCount",
            "AmountPerc",
            "QtyPerc",
            "RemQty",
            "RemAmount",
            "RemAmountPerc",
            "RemQtyPerc"
            //,
            //"tph_ID"
    };

    ///Insert new customer Php Constants
    public static final String insNewCustomerPHP = "p_user_InsNewCustomer.php";
    public static final String insNewCustomerTag = "insNewCustomer";
    public static final String[] insNewCustomerRequestKeys = new String[]{
            "csh_Name",
            "cus_Address",
            "cus_Email",
            "cus_Name",
            "cus_Phone",
            "cus_GeoCode",
            "cus_are_ID",
            "cus_cls_ID",
            "rcs_rot_ID",
            "opt_WhatsappNum",
            "opt_udp_ID",
            "datakey",
            "opt_CompanyCode",
            "opt_CusType",
            "opt_ContactPersonName"
    };
    public static final String[] insNewCustomerJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    ///Select LastVisitHeaderSales Php Constants
    public static final String lastVisitHeaderSalesPHP = "p_user_SelLastDaySales.php";
    public static final String lastVisitHeaderSalesTag = "lastVisitHeaderSales";
    public static final String[] lastVisitHeaderSalesRequestKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "sal_cus_ID",
            "datakey"
    };
    public static final String[] lastVisitHeaderSalesJson = new String[]{
            "sal_ID",
            "sal_number",
            "CreatedDate",
            "CreatedTime",
            "sal_SalesAmount",
            "sal_GoodRtnAmount",
            "sal_FreeGoodAmount",
            "sal_BadRtnAmount",
            "sal_InvoiceAmount",
            "sld_TransTypes"
    };
    ///Select LastVisitDetailsSales Php Constants
    public static final String lastVisitDetailsSalesPHP = "p_user_SelSalesDetails.php";
    public static final String lastVisitDetailsSalesTag = "lastVisitDetailsSales";
    public static final String[] lastVisitDetailsSalesRequestKeys = new String[]{
            "sld_sal_ID",
            "datakey"
    };
    public static final String[] lastVisitDetailsSalesJson = new String[]{
            "prd_Name",
            "prd_Code",
            "prd_UPC",
            "sld_GrandTotal",
            "sld_VatPercent",
            "sld_HigherPrice",
            "sld_HigherQty",
            "sld_HigherUOM",
            "sld_LowerPrice",
            "sld_LowerQty",
            "sld_LowerUOM",
            "sld_TransType",
            "prd_NameArabic"
    };
    ///AppConfig Php Constants
    public static final String AppConfigPHP = "p_offline_appConfig.php";
    public static final String AppConfigTag = "AppConfig";
    public static final String[] AppConfigRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] AppConfigJson = new String[]{
            "apc_Type",
            "apc_Value",
            "apc_Configuration"
    };
    //CusOrderAmt Php Constants
    public static final String CusOrderAmtPHP = "p_user_SelCusOrdAmounts.php";
    public static final String CusOrderAmtTag = "CusOrderAmt";
    public static final String[] CusOrderAmtRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] CusOrderAmtJson = new String[]{
            "cusID",
            "TotalAmount",
            "TotalQuotationAmount"
    };

    //CusMapHeader Php Constants
    public static final String CusMapHeaderPHP = "p_offline_CusMap.php";
    public static final String CusMapHeaderTag = "CusMapHeader";
    public static final String[] CusMapHeaderRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] CusMapHeaderJson = new String[]{
            "cus_ID",
            "cpm_pmg_ID"
    };
    //CusMapDetail Php Constants
    public static final String CusMapDetailPHP = "p_offline_CusMapDetail.php";
    public static final String CusMapDetailTag = "CusMapDetail";
    public static final String[] CusMapDetailRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] CusMapDetailJson = new String[]{
            "cpm_pmg_ID",
            "pmd_prd_ID",
            "pmd_VATPerc",
            "CusItmCode",
            "IsMustSellItem"
    };


    //CusSpecialPriceHeader Php Constants
    public static final String CusSpecialPriceHeaderPHP = "p_offline_cusSplHead.php";
    public static final String CusSpecialPriceHeaderTag = "CusSpecialPriceHeader";
    public static final String[] CusSpecialPriceHeaderRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] CusSpecialPriceHeaderJson = new String[]{
            "rcs_cus_ID",
            "prhID",
            "prh_PayMode",
            "prhCode",
            "prhName",
            "StartDate",
            "EndDate",
            "SDate"

    };
    //CusSpecialPriceDetail Php Constants
    public static final String CusSpecialPriceDetailPHP = "p_offline_cusSplDetail.php";
    public static final String CusSpecialPriceDetailTag = "CusSpecialPriceDetail";
    public static final String[] CusSpecialPriceDetailRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] CusSpecialPriceDetailJson = new String[]{
            "crp_prh_ID",
            "prd_ID",
            "pld_uom_ID",
            "pld_Price",
            "pld_ReturnPrice",
            "StartDate",
            "EndDate"
    };

    // AREA PHP Constants
    public static final String areaPHP = "p_user_SelArea.php";
    public static final String areaTag = "area";
    public static final String[] areaRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] areaJson = new String[]{
            "are_ID",
            "are_Name",
            "are_NameArabic"
    };

    // AREA PHP Constants
    public static final String insCusDocPHP = "p_user_incCusDocs.php";
    public static final String insCusDocTag = "insCusDoc";
    public static final String[] insCusDocRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] insCusDocJson = new String[]{
            "are_ID",
            "are_Name"
    };

    ///Select LastVisitHeaderOrder Php Constants
    public static final String lastVisitHeaderOrderPHP = "p_user_SelLastDayOrders.php";
    public static final String lastVisitHeaderOrderTag = "lastVisitHeaderOrder";
    public static final String[] lastVisitHeaderOrderRequestKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "ord_cus_ID",
            "datakey"
    };
    public static final String[] lastVisitHeaderOrderJson = new String[]{
            "ord_ID",
            "OrderID",
            "CreatedDate",
            "CreatedTime",
            "ord_GrandTotal",
    };

    ///Select LastVisitDetailOrder Php Constants
    public static final String lastVisitDetailOrderPHP = "p_user_SelOrderDetails.php";
    public static final String lastVisitDetailOrderTag = "lastVisitDetailOrder";
    public static final String[] lastVisitDetailOrderRequestKeys = new String[]{
            "odd_ord_ID",
            "datakey"
    };
    public static final String[] lastVisitDetailOrderJson = new String[]{
            "prd_Name",
            "prd_Code",
            "prd_UPC",
            "odd_GrandTotal",
            "odd_VATAmount",
            "odd_HigherPrice",
            "odd_HigherQty",
            "odd_HigherUOM",
            "odd_LowerPrice",
            "odd_LowerQty",
            "odd_LowerUOM",
            "odd_TransType",
            "prd_NameArabic"
    };

    ///Select LastVisitHeaderAr Php Constants
    public static final String lastVisitHeaderArPHP = "p_user_SelLastDayAR.php";
    public static final String lastVisitHeaderArTag = "lastVisitHeaderAr";
    public static final String[] lastVisitHeaderArRequestKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID",
            "datakey"
    };
    public static final String[] lastVisitHeaderArJson = new String[]{
            "arh_ID",
            "arh_ARNumber",
            "CreatedDate",
            "CreatedTime",
            "arh_CollectedAmount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "arp_Image1",
            "arp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };

    ///Select LastVisitDetailAr Php Constants
    public static final String lastVisitDetailArPHP = "p_user_SelARDetails.php";
    public static final String lastVisitDetailArTag = "lastVisitDetailAr";
    public static final String[] lastVisitDetailArRequestKeys = new String[]{
            "ard_ID",
            "datakey"
    };
    public static final String[] lastVisitDetailArJson = new String[]{
            "inv_InvoiceID",
            "Allocated",
            "inv_GrandTotal",
            "invDate",
    };

    ///Select LastVisitHeaderAdvance Php Constants
    public static final String lastVisitHeaderAdvancePHP = "p_user_SelLastDayAP.php";
    public static final String lastVisitHeaderAdvanceTag = "lastVisitHeaderAdvance";
    public static final String[] lastVisitHeaderAdvanceRequestKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "adp_cus_ID",
            "datakey"
    };
    public static final String[] lastVisitHeaderAdvanceJson = new String[]{
            "adp_ID",
            "adp_Number",
            "CreatedDate",
            "CreatedTime",
            "adp_Amount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "adp_ChequeImage",
            "adp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };

    ///Select LastThirtyHeaderSales Php Constants
    public static final String lastThirtyHeaderSalesPHP = "p_user_SelLast30Sales.php";
    public static final String lastThirtyHeaderSalesTag = "lastThirtyHeaderSales";
    public static final String[] lastThirtyHeaderSalesRequestKeys = new String[]{
            "sal_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] lastThirtyHeaderSalesJson = new String[]{
            "sal_ID",
            "sal_number",
            "CreatedDate",
            "CreatedTime",
            "sal_SalesAmount",
            "sal_GoodRtnAmount",
            "sal_FreeGoodAmount",
            "sal_BadRtnAmount",
            "sal_InvoiceAmount",
            "sld_TransTypes"
    };
    ///Select MonthTillDateHeaderSales Php Constants
    public static final String MonthTillDateHeaderSalesPHP = "p_user_SelLast30Sales.php";
    public static final String MonthTillDateHeaderSalesTag = "MonthTillDateHeaderSales";
    public static final String[] MonthTillDateHeaderSalesRequestKeys = new String[]{
            "sal_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] MonthTillDateHeaderSalesJson = new String[]{
            "sal_ID",
            "sal_number",
            "CreatedDate",
            "CreatedTime",
            "sal_SalesAmount",
            "sal_GoodRtnAmount",
            "sal_FreeGoodAmount",
            "sal_BadRtnAmount",
            "sal_InvoiceAmount",
            "sld_TransTypes"
    };
    ///Select LastThirtyHeaderOrder Php Constants
    public static final String lastThirtyHeaderOrderPHP = "p_user_SelLast30Orders.php";
    public static final String lastThirtyHeaderOrderTag = "lastThirtyHeaderOrder";
    public static final String[] lastThirtyHeaderOrderRequestKeys = new String[]{
            "ord_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] lastThirtyHeaderOrderJson = new String[]{
            "ord_ID",
            "OrderID",
            "CreatedDate",
            "CreatedTime",
            "ord_GrandTotal",
    };
    ///Select MonthTillDateHeaderSales Php Constants
    public static final String MonthTillDateHeaderOrderPHP = "p_user_SelLast30Orders.php";
    public static final String MonthTillDateHeaderOrderTag = "MonthTillDateHeaderOrder";
    public static final String[] MonthTillDateHeaderOrderRequestKeys = new String[]{
            "ord_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] MonthTillDateHeaderOrderJson = new String[]{
            "ord_ID",
            "OrderID",
            "CreatedDate",
            "CreatedTime",
            "ord_GrandTotal",
    };
    ///Select LastThirtyHeaderAr Php Constants
    public static final String lastThirtyHeaderArPHP = "p_user_SelLast30AR.php";
    public static final String lastThirtyHeaderArTag = "lastThirtyHeaderAr";
    public static final String[] lastThirtyHeaderArRequestKeys = new String[]{
            "udp_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] lastThirtyHeaderArJson = new String[]{
            "arh_ID",
            "arh_ARNumber",
            "CreatedDate",
            "CreatedTime",
            "arh_CollectedAmount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "arp_Image1",
            "arp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };
    ///Select LastThirtyHeaderAr Php Constants
    public static final String MonthTillDateHeaderArPHP = "p_user_SelLast30AR.php";
    public static final String MonthTillDateHeaderArTag = "MonthTillDateHeaderAr";
    public static final String[] MonthTillDateHeaderArRequestKeys = new String[]{
            "udp_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] MonthTillDateHeaderArJson = new String[]{
            "arh_ID",
            "arh_ARNumber",
            "CreatedDate",
            "CreatedTime",
            "arh_CollectedAmount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "arp_Image1",
            "arp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };
    ///Select LastThirtyHeaderAdvance Php Constants
    public static final String lastThirtyHeaderAPPHP = "p_user_SelLast30AP.php";
    public static final String lastThirtyHeaderAPTag = "lastThirtyHeaderAP";
    public static final String[] lastThirtyHeaderAPRequestKeys = new String[]{
            "udp_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] lastThirtyHeaderAPJson = new String[]{
            "adp_ID",
            "adp_Number",
            "CreatedDate",
            "CreatedTime",
            "adp_Amount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "adp_ChequeImage",
            "adp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };
    ///Select LastThirtyHeaderAdvance Php Constants
    public static final String MonthTillDateHeaderAPPHP = "p_user_SelLast30AP.php";
    public static final String MonthTillDateHeaderAPTag = "MonthTillDateHeaderAP";
    public static final String[] MonthTillDateHeaderAPRequestKeys = new String[]{
            "udp_rot_ID",
            "fromDate",
            "toDate",
            "cus_ID",
            "datakey"
    };
    public static final String[] MonthTillDateHeaderAPJson = new String[]{
            "adp_ID",
            "adp_Number",
            "CreatedDate",
            "CreatedTime",
            "adp_Amount",
            "adp_PaymentMode",
            "adp_ChequeDate",
            "adp_ChequeImage",
            "adp_ChequeNo",
            "bnk_Name",
            "bnk_NameArabic"
    };
    ///Select SalesSummary Php Constants
    public static final String salesSummaryPHP = "p_user_SelSalesDetSumm.php";
    public static final String salesSummaryTag = "salesSummary";
    public static final String[] salesSummaryRequestKeys = new String[]{
            "sld_sal_ID",
            "datakey"
    };
    public static final String[] salesSummaryJson = new String[]{
            "sld_sal_ID",
            "sld_TransType",
            "sld_LineTotal",
            "sld_Discount",
            "sld_LineVAT",
            "sld_GrandTotal",
    };
    //    ///Select LastVisitHeaderSales Php Constants
//    public static final String lastVisitHeaderPHP = "p_user_SelLastDaySales.php";
//    public static final String lastVisitHeaderTag = "lastVisitHeader";
//    public static final String[] lastVisitHeaderRequestKeys = new String[]{
//            "udp_usr_ID",
//            "udp_ID",
//            "sal_cus_ID",
//            "datakey"
//    };
//    public static final String[] lastVisitHeaderJson = new String[]{
//            "sal_ID",
//            "sal_number",
//            "CreatedDate",
//            "CreatedTime",
//            "sal_SalesAmount",
//            "sal_GoodRtnAmount",
//            "sal_FreeGoodAmount",
//            "sal_BadRtnAmount"
//    };
//    ///Select LastVisitDetailsSales Php Constants
//    public static final String lastVisitDetailsPHP = "p_user_SelSalesDetails.php";
//    public static final String lastVisitDetailsTag = "lastVisitDetails";
//    public static final String[] lastVisitDetailsRequestKeys = new String[]{
//            "sld_sal_ID",
//            "datakey"
//    };
//    public static final String[] lastVisitDetailsJson = new String[]{
//            "prd_Name",
//            "prd_Code",
//            "prd_UPC",
//            "sld_GrandTotal",
//            "sld_VatPercent",
//            "sld_CasePrice",
//            "sld_CaseQty",
//            "sld_PiecePrice",
//            "sld_PieceQty",
//            "sld_TransType"
//    };
//    ///AppConfig Php Constants
//    public static final String AppConfigPHP = "p_offline_appConfig.php";
//    public static final String AppConfigTag = "AppConfig";
//    public static final String[] AppConfigRequestKeys = new String[]{
//            "datakey"
//    };
//    public static final String[] AppConfigJson = new String[]{
//            "apc_Type",
//            "apc_Value",
//            "apc_Configuration"
//    };
//    //CusMapHeader Php Constants
//    public static final String CusMapHeaderPHP = "p_offline_CusMap.php";
//    public static final String CusMapHeaderTag = "CusMapHeader";
//    public static final String[] CusMapHeaderRequestKeys = new String[]{
//            "rot_ID",
//            "datakey"
//    };
//    public static final String[] CusMapHeaderJson = new String[]{
//            "cus_ID",
//            "cpm_pmg_ID"
//    };
//    //CusMapDetail Php Constants
//    public static final String CusMapDetailPHP = "p_offline_CusMapDetail.php";
//    public static final String CusMapDetailTag = "CusMapDetail";
//    public static final String[] CusMapDetailRequestKeys = new String[]{
//            "rot_ID",
//            "datakey"
//    };
//    public static final String[] CusMapDetailJson = new String[]{
//            "cpm_pmg_ID",
//            "pmd_prd_ID",
//            "pmd_VATPerc"
//    };
//}
//  Target Package Details Constants
    public static final String PackageDetailsPHP = "p_user_SelPackageDetails.php";
    public static final String PackageDetailsTag = "PackageDetails";
    public static final String[] PackageDetailsRequestKeys = new String[]{
            "tpd_tph_ID",
            "datakey"
    };
    public static final String[] PackageDetailsJson = new String[]{
            "prd_Code",
            "prd_Name",
            "cat_Name",
            "sct_Name",
            "brd_Name",
            "tpd_Amount",
            "tpd_Qty",
            "prd_NameArabic",
            "cat_NameArabic",
            "sct_NameArabic",
            "brd_NameArabic"
    };
    // Type PHP Constants
    public static final String typePHP = "p_user_SelType.php";
    public static final String typeTag = "type";
    public static final String[] typeRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] typeJson = new String[]{
            "cls_ID",
            "cls_Name",
            "cls_NameArabic"
    };

    //Merchandising

    //Upload image PHP Constants
    public static final String uploadImagePHP = "p_user_uploadImage.php";
    public static final String uploadPettyCash = "Invoice/InsSettlementPettyCashImg";
    public static final String uploadImageTag = "uploadImage";
    public static final String uploadCompetitorImageTag = "uploadCompetitorImage";
    public static final String uploadSurveyImageTag = "uploadSurveyImage";
    public static final String uploadAssetSurveyImageTag = "uploadAssetSurveyImage";
    public static final String uploadProductComplaintImageTag = "uploadProductComplaintImage";
    public static final String uploadCustomerActivityTag = "uploadCustomerActivityImage";
    public static final String[] uploadImageRequestKeys = new String[]{
            "data",
            "userID",
            "dphID",
            "custID",
            "datakey"
    };
    public static final String[] uploadImageJson = new String[]{

    };
    //Upload image PHP Constants
    public static final String uploadPendingPHP = "Invoice/PostTransactionalImage";
    public static final String uploadPendingImageTag = "uploadPendingImage";
    public static final String[] uploadPendingImageRequestKeys = new String[]{
            "InvoiceID",
            "UserID",
            "AttachType"
    };
    public static final String[] uploadPendingImageJson = new String[]{
            "Mode",
            "Status"
    };
    //Upload image PHP Constants
    public static final String uploadReturnPHP = "Return/PostScheduleRtnImage";
    public static final String uploadReturnImageTag = "uploadPendingImage";
    public static final String[] uploadReturnImageRequestKeys = new String[]{
            "prdID",
            "TransID"
    };
    public static final String[] uploadreturnImageJson = new String[]{
            "Res",
            "Message"
    };
    //Upload image PHP Constants
    public static final String uploadPendingCompletePHP = "Invoice/GenerateDN_StampedPDF";
    public static final String uploadPendingImageCompleteTag = "uploadPendingCompleteImage";
    public static final String[] uploadPendingImageRequestCompleteKeys = new String[]{

    };
    public static final String[] uploadPendingImageCompleteJson = new String[]{
            "Mode",
            "Status"
    };


    //Upload imageurl PHP Constant
    public static final String uploadBeforeImageUrlPHP = "p_user_beforeMerchImages.php";
    public static final String uploadAfterImageUrlPHP = "p_user_afterMerchImages.php";
    public static final String uploadImageUrlTag = "uploadImageurl";
    public static final String[] uploadImageUrlRequestKeys = new String[]{
            "cusID",
            "ucpID",
            "usrID",
            "dphID",
            "Image",
            "Remarks",
            "CreatedDate",
            "Type",
            "datakey",
            "CompanyCode"
    };

    public static final String[] uploadImageUrlJson = new String[]{
            "flag",
            "Response"
    };

    //brochure Php Constants
    public static final String selBrochurePHP = "p_user_selCustBrochure.php";
    public static final String selBrochureTag = "selBrochure";
    public static final String[] selBrochureRequestKeys = new String[]{
            "cbr_rot_ID",
            "datakey"
    };
    public static final String[] selBrochureJson = new String[]{
            "cbr_cus_ID",
            "cbr_Name",
            "cbr_Path",
            "cbr_NameArabic"

    };

    //selcusTask Php Constants
    public static final String cusTaskPHP = "p_user_selCusTasks.php";
    public static final String cusTaskTag = "cusTask";
    public static final String[] cusTaskRequestKeys = new String[]{
            "cst_rot_ID",
            "datakey"
    };
    public static final String[] cusTaskJson = new String[]{
            "cst_ID",
            "cst_cus_ID",
            "cst_brd_ID",
            "CreatedDate",
            "DueDate",
            "cst_Desc",
            "cst_ReferenceImage",
            "cst_Name",
            "cst_MandColumns",
            "cst_ArabicName",
            "cst_DescArabic"

    };

    //selcusTask Php Constants
    public static final String insTaskPHP = "p_user_insCustomerTask.php";

    //display agreement Php Constants
    public static final String displayAgreementPHP = "p_agreement_selAgreement.php";
    public static final String displayAgreementTag = "displayAgreement";
    public static final String[] displayAgreementRequestKeys = new String[]{
            "dag_cus_ID",
            "datakey"
    };
    public static final String[] displayAgreementJson = new String[]{
            "dag_Number",
            "dag_ID",
            "Stats",
            "ArabicStatus",
            "agt_Name",
            "agt_ArabicName",
            "period"

    };

    //display agreement History Php Constants
    public static final String displayAgreementHistoryPHP = "p_agreement_selAgreementHistory.php";
    public static final String displayAgreementHistoryTag = "displayAgreementHistory";
    public static final String[] displayAgreementHistoryRequestKeys = new String[]{
            "dag_cus_ID",
            "dag_dph_ID",
            "datakey"
    };
    public static final String[] displayAgreementHistoryJson = new String[]{
            "dag_Number",
            "dag_ID",
            "Stats",
            "ArabicStatus",
            "agt_Name",
            "agt_ArabicName",
            "period"
    };

    //agreement type Php Constants
    public static final String agreementTypePHP = "p_agreement_SelType.php";
    public static final String agreementTypeTag = "agreementType";
    public static final String[] agreementTypeRequestKeys = new String[]{

            "datakey"
    };
    public static final String[] agreementTypeJson = new String[]{
            "agt_ID",
            "agt_Name",
            "agt_ArabicName"


    };

    //agreement category Php Constants
    public static final String agreementCatPHP = "p_agreement_selAgrCat.php";
    public static final String agreementCatTag = "agreementCat";
    public static final String[] agreementCatRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] agreementCatJson = new String[]{
            "act_ID",
            "act_Name",
            "act_Code",
            "act_NameArabic"


    };

    //agreement subcategory Php Constants
    public static final String agreementSubCatPHP = "p_agreement_selAgrSubCat.php";
    public static final String agreementSubCatTag = "agreementSubCat";
    public static final String[] agreementSubCatRequestKeys = new String[]{
            "asc_act_ID",
            "datakey"
    };
    public static final String[] agreementSubCatJson = new String[]{
            "asc_ID",
            "asc_Name",
            "asc_Code",
            "asc_ArabicName"


    };

    //agreement terms Php Constants
    public static final String agreementTermsPHP = "p_agreement_selAgrPayTerm.php";
    public static final String agreementTermsTag = "agreementTerms";
    public static final String[] agreementTermsRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] agreementTermsJson = new String[]{
            "apt_ID",
            "apt_Name",
            "apt_ArabicName"
    };

    //agreement offerType Php Constants
    public static final String agreementOfferTypePHP = "p_agreement_selAgrOffer.php";
    public static final String agreementOfferTypeTag = "agreementOfferType";
    public static final String[] agreementOfferTypeRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] agreementOfferTypeJson = new String[]{
            "ago_ID",
            "ago_Name",
            "ago_ArabicName"
    };

    //insDisplayAgreement Php Constants
    public static final String insDisplayAgreementTypePHP = "p_agreement_insDisplayAgreement.php";

    //agreement detail Php Constants
    public static final String selAgreementDetailPHP = "p_agreement_selAgreementDetails.php";
    public static final String selAgreementDetailTag = "selAgreementDetail";
    public static final String[] selAgreementDetailRequestKeys = new String[]{
            "dag_ID",
            "datakey"
    };
    public static final String[] selAgreementDetailJson = new String[]{
            "agt_Name",
            "agt_ArabicName",
            "act_Name",
            "act_NameArabic",
            "asc_Name",
            "asc_ArabicName",
            "brd_Name",
            "brd_NameArabic",
            "ago_Name",
            "ago_ArabicName",
            "StartDate",
            "EndDate",
            "apt_Name",
            "apt_ArabicName",
            "dag_TotalAmount",
            "dag_MonthlyAmount",
            "dag_Image",
            "dag_Attachment",
            "dag_Remarks"

    };

    //compitetor brand Php Constants
    public static final String CompetitorBrandPHP = "p_user_CompetitorBrand.php";
    public static final String CompetitorBrandTag = "CompetitorBrand";
    public static final String[] CompetitorBrandRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] CompetitorBrandJson = new String[]{
            "cmb_com_ID",
            "cmb_brd_ID"
    };

    //Customer Survey PHP Constants
    public static final String customerSurveyPHP = "p_user_SelCusSurvey.php";
    public static final String customerSurveyTag = "customerSurvey";
    public static final String[] customerSurveyRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] customerSurveyJson = new String[]{
            "cus_ID",
            "srm_ID",
            "qsm_ID",
            "Question",
            "qsm_ArabicQuestion",
            "Comments",
            "Answer",
            "qsq_ArabicAnswer",
            "AnswerOrder",
            "TypeID",
            "MandQuestion",
            "QuestionOrder",
            "IsAnswer",
            "AID",
            "srm_Name",
            "srm_ArabicName",
            "crs_MandColumns",
            "cmdQstn",
            "srm_Number"
    };

    //Customer Asset Survey PHP Constants
    public static final String assetsSurveyPHP = "p_user_SelAssetSurvey.php";
    public static final String assetsSurveyTag = "assetsSurvey";
    public static final String[] assetsSurveyRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] assetsSurveyJson = new String[]{
            "cus_ID",
            "ast_ID",
            "QID",
            "Question",
            "Comments",
            "QOrder",
            "QType",
            "IsMandatory",
            "Answer",
            "AOrder",
            "IsAnswer",
            "AID",
            "aqm_ArabicQuestion",
            "aqd_ArabicAnswer"
    };

    // Insert Survey Activity
    public static final String insSurveyPHP = "p_user_Survey.php";
    public static final String insSurveyTag = "insSurvey";
    public static final String[] insSurveyKeys = new String[]{
            "udpID",
            "cusID",
            "cseID",
            "usrID",
            "JsonValue",
            "CreatedDate",
            "datakey",
            "Company",
            "srhNumber"
    };

    public static final String[] insSurveyJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };

    //Select Customer Assets PHP Constants
    public static final String customerCoolersPHP = "p_user_selCustAssets.php";
    public static final String customerCoolersTag = "customerCoolers";
    public static final String[] customerCoolersRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] customerCoolersJson = new String[]{
            "asc_ID",
            "asc_Name",
            "asc_Code",
            "ast_Name",
            "ast_Planogram",//5
            "cus_ID",
            "ast_Capacity",
            "ast_ID",
            "asc_MandColumns",
            "asc_ArabicName",//10
            "AssetMasterID",
            "asc_ArCode",//12
            "ast_ArName"//12
            // "TransID"

    };
    //Update AssetTracking PHP Constant
    public static final String updateAssetTrackingPHP = "p_user_insCusAssetTracking.php";
    public static final String updateAssetTrackingTag = "updateAssetTracking";
    public static final String[] updateAssetTrackingRequestKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "ascID",
            "image",
            "ucp_ID",
            "JsonValue",
            "CreatedDate",
            "ReasonID",
            "AssetMasterID",
            "datakey"
    };

    public static final String[] updateAssetTrackingJson = new String[]{
            "flag",
            "Response"
    };

    //Inner Locations Php Constants
    public static final String InnerLocationsPHP = "p_offline_InnerLocations.php";
    public static final String InnerLocationsTag = "InnerLocations";
    public static final String[] InnerLocationsRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] InnerLocationsJson = new String[]{
            "inl_ID",
            "inl_Name",
            "inl_IsMandatory",
            "inl_Type",
            "inl_NameArabic"
    };
    // GetImageUrl PHP Constants
    public static final String getImageUrlPHP = "p_user_SelOutStockImageUrl.php";

    //Insert Out of Stock Msg Header
    public static final String insOutOfStockHeaderPHP = "p_user_insOutofStockHeaderMsg.php";
    public static final String insStockHeaderTag = "insStockHeader";
    public static final String[] insStockHeaderKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "desc",
            "datakey"
    };
    public static final String[] insStockHeaderJson = new String[]{
            "flag",
            "Response"
    };


    // Insert Competitor Activity
    public static final String insCompActPHP = "p_user_insCompetitorActivity.php";
    public static final String insCompActTag = "insCompAct";
    public static final String[] insCompActKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "comID",
            "cptID",
            "startDate",
            "endDate",
            "desc",
            "spaceVisibility",
            "remark",
            "ucp_ID",
            "jsonValue",
            "CreatedDate",
            "datakey",
            "Company"
    };

    public static final String[] insCompActJson = new String[]{
            "Response",
            "flag"
    };


    //OutOfStock insert Php Constants
    public static final String OutOfStockInsertPHP = "p_user_InsOutofStock.php";
    public static final String OutOfStockInsertTag = "OutOfStockInsert";
    public static final String[] OutOfStockInsertRequestKeys = new String[]{
            "XmlOutHeader",
            "XmlOutDetail",
            "XmlItems",
            "datakey",
            "osh_CompanyCode"
    };
    public static final String[] OutOfStockInsertJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // Item availability insertion Php Constants
    public static final String insItemAvailPHP = "p_user_insItemAvilability.php";
    public static final String insItemAvailTag = "insItemAvail";
    public static final String[] insItemAvailRequestKeys = new String[]{
            "iah_cus_ID",
            "iah_dph_ID",
            "iah_usr_ID",
            "iah_rot_ID",
            "iah_ucp_ID",
            "jsonValue",
            "CreatedDate",
            "datakey",
            "iah_CompanyCode"
    };
    public static final String[] insItemAvailJson = new String[]{
            "Res",
            "Title",
            "Descr"

    };
    //Competitor Activity PHP Constants
    public static final String competitorActivityPHP = "p_offline_competitorActivity.php";
    public static final String competitorActivityTag = "competitorActivity";
    public static final String[] competitorActivityRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] competitorActivityJson = new String[]{
            "cpt_ID",
            "cpt_Name",
            "cpt_ArabicName"
    };

    //Competitors PHP Constants
    public static final String competitorsPHP = "p_offline_competitors.php";
    public static final String competitorsTag = "competitors";
    public static final String[] competitorsRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] competitorsJson = new String[]{
            "com_ID",
            "com_Name",
            "com_ArabicName"
    };

    //Complaints PHP Constants
    public static final String complaintsPHP = "p_user_complaints.php";
    public static final String complaintsTag = "complaints";
    public static final String[] complaintsRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] complaintsJson = new String[]{
            "cmn_ID",
            "cmn_Name",
            "cmn_Type",
            "cmn_ArabicName"
    };

    // Insert General Complaints
    public static final String insGeneralComplaintPHP = "p_user_insGeneralComp.php";
    public static final String insGenCompTag = "insGenComp";
    public static final String[] insGenCompKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "complaintName",
            "cusMobile",
            "gComplaintID",
            "complaint",
            "ucp_ID",
            "CreatedDate",
            "datakey",
            "CompanyCode"
    };
    public static final String[] insGenCompJson = new String[]{
            "Response",
            "flag"
    };
    // Insert Product Complaints
    public static final String insProductComplaintPHP = "p_user_insProductComp.php";
    public static final String insProdCompTag = "insProdComp";
    public static final String[] insProdCompKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "prdID",
            "batchCode",
            "pComplaintID",
            "name",
            "desc",
            "productionDate",
            "ucp_ID",
            "mobile",
            "psc_Image",
            "datakey",
            "CompanyCode"
    };

    public static final String[] insProdCompJson = new String[]{
            "Response",
            "flag"
    };

    // Insert General Message
    public static final String insGenMsgPHP = "p_user_insGeneralMsg.php";
    public static final String insGenMsgTag = "insGenMsg";
    public static final String[] insGenMsgKeys = new String[]{
            "cgm_cus_ID",
            "cgm_ucp_ID",
            "cgm_usr_ID",
            "cgm_dph_ID",
            "cgm_Desc",
            "datakey"
    };
    public static final String[] insGenMsgJson = new String[]{
            "Response",
            "flag"
    };


    // Insert Out of stock Detail
    public static final String insOutOfStockDetailPHP = "p_user_insOutofStockDetail.php";
    public static final String insStockDetailTag = "insStockDetails";
    public static final String[] insStockDetailKeys = new String[]{
            "coh_cus_ID",
            "ucp_ID",
            "coh_usr_ID",
            "coh_dph_ID",
            "coh_Desc",
            "jsonValue",
            "datakey"
    };
    public static final String[] insStockDetailJson = new String[]{
            "Response",
            "flag"
    };

    // Insert Item Retail Price PHP Constants
    public static final String insCusRetailPricePHP = "p_user_insCusRetPrice.php";
    public static final String insCusRetailPriceTag = "insCusRetailPrice";
    public static final String[] insCusRetailPriceRequestKeys = new String[]{
            "datakey", "crp_cus_ID", "crp_dph_ID", "crp_ucp_ID", "crp_usr_ID", "JsonValue", "CreatedDate","crp_CompanyCode"
    };
    public static final String[] insCusRetailPriceJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };
    //Merchandising
    // enforce master data PHP Constants
    public static final String masterDataNotificationPHP = "p_user_MasterDataNotification.php";
    public static final String masterDataNotificationTag = "masterDataNotification";
    public static final String[] masterDataNotificationRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] masterDataNotificationJson = new String[]{
            "mdn_ID",
            "mdn_rot_ID",
            "Remarks",
            "Status",
            "mdn_VanStock",
            "mdn_LogFile"
    };

    //Van Stock
    public static final String SelVanStockPHP = "p_user_SelVanStock.php";
    public static final String SelVanStockTag = "SelVanStock";
    public static final String[] SelVanStockRequestKeys = new String[]{
            "vsn_udpID",
            "datakey"
    };
    public static final String[] SelVanStockJson = new String[]{
            "vsn_ID",
            "vsn_udpID",
            "vsn_rot_ID",
            "vsn_prd_ID",
            "vsn_Qty",
            "vsn_Type"
    };

    // update enforce master data PHP Constants
    public static final String UpdateMasterDataNotificationPHP = "p_user_UpdateMasterDataNotification.php";
    public static final String UpdateMasterDataNotificationTag = "UpdateMasterDataNotification";
    public static final String[] UpdateMasterDataNotificationRequestKeys = new String[]{
            "mdn_ID",
            "datakey"
    };
    public static final String[] UpdateMasterDataNotificationJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // opening stock qty PHP Constants
    public static final String OpeningStockPHP = "p_user_SelOpeningStock.php";
    public static final String OpeningStockTag = "OpeningStock";
    public static final String[] OpeningStockRequestKeys = new String[]{
            "rot_ID",
            "udpID",
            "datakey"
    };
    public static final String[] OpeningStockJson = new String[]{
            "lih_ID",
            "lih_TransID",
            "TransDate",
            "lid_prd_ID",
            "lid_OpenHigherUom",
            "lid_OpenHigherQty",
            "lid_OpenLowerUom",
            "lid_OpenLowerQty"
    };

    // opening stock qty PHP Constants
    public static final String OpeningBadStockPHP = "p_user_SelBadReturnOpeningStock.php";
    public static final String OpeningBadStockTag = "OpeningBadStock";
    public static final String[] OpeningBadStockRequestKeys = new String[]{
            "rot_ID",
            "udpID",
            "datakey"
    };
    public static final String[] OpeningBadStockJson = new String[]{
            "lih_ID",
            "lih_TransID",
            "TransDate",
            "prd_ID",
            "OpenHigherUom",
            "OpenHigherQty",
            "OpenLowerUom",
            "OpenLowerQty",
            "TotalQty"

    };
    // Total cash subType PHP Constants
    public static final String TotalCashSubTypePHP = "p_user_SeltoatalCashWithMode.php";
    public static final String TotalCashSubTypeTag = "TotalCashSubType";
    public static final String[] TotalCashSubTypeRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] TotalCashSubTypeJson = new String[]{
            "Mode",
            "Amount"
    };

    // Settlement KPI PHP Constants
    public static final String SettlementKpiPHP = "p_user_SettlementDetails.php";
    public static final String SettlementKpiTag = "settlementKpi";
    public static final String[] SettlementKpiRequestKeys = new String[]{
            "rotID",
            "UdpID",
            "datakey"
    };
    public static final String[] SettlementKpiJson = new String[]{
            "ColAmount",
            "Variance",
            "Total",
            "Mode"
    };

    // Cheque Details KPI PHP Constants
    public static final String ChequeDetailsKpiPHP = "p_user_SettlementChequeDetails.php";
    public static final String ChequeDetailsKpiTag = "ChequeDetailsKpi";
    public static final String[] ChequeDetailsKpiRequestKeys = new String[]{
            "UdpID",
            "datakey"
    };
    public static final String[] ChequeDetailsKpiJson = new String[]{
            "ChequeNo",
            "Amount",
            "ChequeDate",
            "Bank"
    };
    ///Load In HomeKpi List Php Constants
    public static final String LoadInHeaderListPHP = "p_user_SelLoadInHeader.php";
    public static final String LoadInHeaderListTag = "LoadInListKpi";
    public static final String[] LoadInHeaderListRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadInHeaderListJson = new String[]{
            "lih_ID",
            "lih_rot_ID",
            "lih_TransID",
            "lih_lrh_ID",
            "lih_emp_ID",
            "CreatedDate",
            "CreatedTime",
            "Status"
    };
    ///Load Transfer Good Count Kpi Php Constants
    public static final String LoadTransferGdCountPHP = "p_user_SelLTGDCount.php";
    public static final String LoadTransferGdCountTag = "LTGdCount";
    public static final String[] LoadTransferGdCountRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] LoadTransferGdCountJson = new String[]{
            "LoadTransfered",
            "LoadNotTransfered",
            "LTCount"
    };

    ///Load Transfer Bad Count Kpi Php Constants
    public static final String LoadTransferBdCountPHP = "p_user_SelLTBDCount.php";
    public static final String LoadTransferBdCountTag = "LTBdCount";
    public static final String[] LoadTransferBdCountRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] LoadTransferBdCountJson = new String[]{
            "LoadTransfered",
            "LoadNotTransfered",
            "LTCount"
    };

    // LoadTranfer Good Header KPI PHP Constants
    public static final String LoadTransferGdListKpiPHP = "p_user_SelLoadTransferGD.php";
    public static final String LoadTransferGdListKpiTag = "LTGdListKpi";
    public static final String[] LoadTransferGdListKpiRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadTransferGdListKpiJson = new String[]{
            "lth_ID",
            "usr_Name",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Name",
            "lth_Type",
            "CreatedDate",
            "CreatedTime",
            "Status"
    };

    // LoadTranfer Bad Header KPI PHP Constants
    public static final String LoadTransferBdListKpiPHP = "p_user_SelLoadTransferBD.php";
    public static final String LoadTransferBdListKpiTag = "LTBdListKpi";
    public static final String[] LoadTransferBdListKpiRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadTransferBdListKpiJson = new String[]{
            "lth_ID",
            "usr_Name",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Name",
            "lth_Type",
            "CreatedDate",
            "CreatedTime",
            "Status"
    };
    // LoadTranfer Good Detail KPI PHP Constants
    public static final String LoadTransferDetailKpiPHP = "LoadTransfer/SelLoadTransferDetailwithBatch";
    public static final String LoadTransferDetailKpiTag = "LTGdDetailKpi";
    public static final String[] LoadTransferDetailKpiRequestKeys = new String[]{
            "ltd_lth_ID",
            "rotID"
    };
    public static final String[] LoadTransferDetailKpiJson = new String[]{
            "ltd_ID",
            "ltd_prd_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "prd_cat_ID",
            "prd_sct_ID",
            "ltd_OffloadLUOM",
            "ltd_OffloadLQty",
            "ltd_OffloadHUOM",
            "ltd_OffloadHQty",
            "prd_IsBatchItem"
    };
    public static final String[] LoadTransferDetailbatchJson = new String[]{
            "ltb_ID",
            "ltb_lth_ID",
            "ltb_ltd_ID",
            "ltb_BatchNum",
            "ltb_BatchQty",
            "ltb_prd_ID",
            "CreatedDate",
            "ModifiedDate",
            "BaseUOM"
    };

    // LoadOut Good List KPI PHP Constants
    public static final String LoadOutGDListKpiPHP = "p_user_SelLoadOutGD.php";
    public static final String LoadOutGDListKpiTag = "LoadOutGDKpi";
    public static final String[] LoadOutGDListKpiRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadOutGDListKpiJson = new String[]{
            "loh_ID",
            "usr_Name",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Name",
            "CreatedDate",
            "CreatedTime",
            "Status",
            "loh_HeaderID"
    };
    // LoadOut Bad List KPI PHP Constants
    public static final String LoadOutBDListKpiPHP = "p_user_SelLoadOutBD.php";
    public static final String LoadOutBDListKpiTag = "LoadOutBDKpi";
    public static final String[] LoadOutBDListKpiRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] LoadOutBDListKpiJson = new String[]{
            "loh_ID",
            "usr_Name",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Name",
            "CreatedDate",
            "CreatedTime",
            "Status",
            "loh_HeaderID"
    };
    // LoadOut Good Detail KPI PHP Constants
    public static final String LoadOutGDDetailKpiPHP = "LoadOut/SelectLOGDDetailwithBatch";
    public static final String LoadOutGDDetailKpiTag = "LoadOutGDDetailKpi";
    public static final String[] LoadOutGDDetailKpiRequestKeys = new String[]{
            "lod_loh_ID",
            "rotID",
            "query",
            "datakey"
    };
    public static final String[] LoadOutGDDetailKpiJson = new String[]{
            "lod_itm_ID",//0
            "prd_Name",//1
            "prd_NameArabic",//2
            "prd_Code",//3
            "lod_ID",//4
            "lod_EndStock_H_UOMID",//5
            "lod_EndStock_H_UOM",//6
            "lod_EndStock_H_Qty",//7
            "lod_EndStock_L_UOMID",//8
            "lod_EndStock_L_UOM",//9
            "lod_EndStock_L_Qty",//10
            "lod_Offload_H_UOMID",//11
            "lod_Offload_H_UOM",//12
            "lod_Offload_H_Qty",//13
            "lod_Offload_L_UOMID",//14
            "lod_Offload_L_UOM",//15
            "lod_Offload_L_Qty",//16
            "lod_Adj_H_UOMID",//17
            "lod_Adj_H_UOM",//18
            "lod_Adj_H_Qty",//19
            "lod_Adj_L_UOMID",//20
            "lod_Adj_L_UOM",//21
            "lod_Adj_L_Qty",//22
            "prd_cat_ID",//23
            "prd_sct_ID",//24
            "GDBatchSerial",//25
            "prd_IsBatchItem"//26
    };
    public static final String[] LoadOutGDBatchDetailKpiJson = new String[]{
            "lgb_ID",
            "lgb_Code",
            "lgb_loh_ID",
            "lgb_lod_ID",
            "lgb_Qty",
            "lgb_prd_ID",
            "BatchDate"
    };
    // LoadOut Bad Detail KPI PHP Constants
    public static final String LoadOutBDDetailKpiPHP = "LoadOut/SelectLOBDDetailwithBatch";
    public static final String LoadOutBDDetailKpiTag = "LoadOutBDDetailKpi";
    public static final String[] LoadOutBDDetailKpiRequestKeys = new String[]{
            "lod_loh_ID",
            "rotID",
            "query",
            "datakey"
    };
    public static final String[] LoadOutBDDetailKpiJson = new String[]{
            "lod_itm_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "lod_ID",
            "lod_EndStockHUOMID",
            "lod_EndStockHUOM",
            "lod_EndStockHQty",
            "lod_EndStockLUOMID",
            "lod_EndStockLUOM",
            "lod_EndStockLQty",
            "lod_OffloadHUOMID",
            "lod_OffloadHUOM",
            "lod_OffloadHQty",
            "lod_OffloadLUOMID",
            "lod_OffloadLUOM",
            "lod_OffloadLQty",
            "lod_AdjHUOMID",
            "lod_AdjHUOM",
            "lod_AdjHQty",
            "lod_AdjLUOMID",
            "lod_AdjLUOM",
            "lod_AdjLQty",
            "prd_cat_ID",
            "prd_sct_ID",
            "BDBatchSerial",
            "prd_IsBatchItem"
    };

    public static final String[] LoadOutBadBatchDetailKpiJson = new String[]{
            "lbb_ID",
            "lbb_Code",
            "lbb_loh_ID",
            "lbb_lod_ID",
            "llb_Qty",
            "lbb_prd_ID",
            "BatchDate"
    };

    ///Load Out Good Count Kpi Php Constants
    public static final String LoadOutGdCountPHP = "p_user_SelLOGDCount.php";
    public static final String LoadOutGdCountTag = "LOGDCount";
    public static final String[] LoadOutGdCountRequestKeys = new String[]{
            "loh_udp_ID",
            "datakey"
    };
    public static final String[] LoadOutGdCountJson = new String[]{
            "LoadOutCount",
            "EndStockCount",
            "OffloadCount",
            "AdjCount"
    };
    ///Load Out Bad Count Kpi Php Constants
    public static final String LoadOutBdCountPHP = "p_user_SelLOBDCount.php";
    public static final String LoadOutBdCountTag = "LOBDCount";
    public static final String[] LoadOutBdCountRequestKeys = new String[]{
            "loh_udp_ID",
            "datakey"
    };
    public static final String[] LoadOutBdCountJson = new String[]{
            "LoadOutCount",
            "OffloadCount",
            "AdjCount"
    };

    ///Route Map Php Constants
    //public static final String routeMapPHP = "https://track.dev-ts.online/DigitsApp/Find_Opt_Route";
    public static final String routeMapPHP = "http://196.223.152.42:81/DigitsApp/Find_Opt_Route";

    public static final String routeMapTag = "routeMap";
    public static final String[] routeMapRequestKeys = new String[]{
            "inputParams"

    };
    public static final String[] routeMapJson = new String[]{
            "totalKms",
            "totalTime",
            "code"
    };

    //Footer Logo Php Constants
    public static final String footerLogoPHP = "p_user_footerLogo.php";
    public static final String footerLogoTag = "FooterLogo";
    public static final String[] footerLogoRequestKeys = new String[]{
            "datakey"
    };
    public static final String[] footerLogoJson = new String[]{
            "footerImage",
            "platform",
            "rel_date"
    };

    //CustomerActivity Header PHP Constants
    public static final String CusActivityPHP = "p_user_NewCustomerActivity.php";
    public static final String CusActivityTag = "newCusHeaderActivity";
    public static final String[] CusActivityRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] CusActivityJson = new String[]{
            "cah_ID",
            "cah_Code",
            "cah_Name",
            "cah_Description",
            "cah_StartDate",
            "cah_EndDate",
            "Status",
            "cad_ID",
            "cad_Code",
            "cad_Name",
            "cad_Description",
            "cad_DueDate",
            "cad_ReferenceImage",
            "cad_SortOrder",
            "DetailCount",
            "cah_cus_ID",
            "cad_Type",
            "cai_CaptureImage",
            "cad_Remarks",
            "cah_ArabicName",
            "cad_ArabicName",
            "cad_TypeArabic"
    };

    // Insert Competitor Activity
    public static final String insCusActivityDetailPHP = "p_user_InsCusActivityDetail.php";
    public static final String CusActivityDetailTag = "insCusActivityDetail";
    public static final String[] CusActivityDetailKeys = new String[]{
            "cad_ID",
            "cad_Remarks",
            "cai_CaptureImage",
            "userId",
            "cah_udp_ID",
            "cah_cse_ID",
            "cah_TransID",
            "datakey",
            "cah_CompanyCode"
    };

    public static final String[] CusActivityDetailJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };


    ///requestType Php Constants
    public static final String requestTypePhp = "p_user_SelNewRequestType.php";
    public static final String requestTypeTag = "requestType";
    public static final String[] requestTypeRequestKeys = new String[]{
            "datakey"

    };
    public static final String[] requestTypeJson = new String[]{
            "rqt_ID",
            "rqt_Name",
            "rqt_ArabicName"
    };

    public static final String insCusRequestDetailPHP = "p_user_InsNewRequest.php";
    public static final String CusRequestDetailTag = "insCusRequestDetail";
    public static final String[] CusRequestDetailKeys = new String[]{
            "req_Code",
            "req_Description",
            "req_RequestType",
            "UserId",
            "Status",
            "rei_Image",
            "req_cus_ID",
            "req_udp_ID",
            "req_cse_ID",
            "req_TransID",
            "datakey",
            "CompanyCode"
    };

    public static final String[] CusRequestDetailJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };

    public static final String selCusRequestResponseDetailPHP = "p_user_SelNewRequest.php";
    public static final String CusRequestResponseDetailTag = "selResponseDetail";
    public static final String[] CusRequestResponseDetailKeys = new String[]{
            "rotID",
            "datakey"
    };

    public static final String[] CusRequestResponseDetailJson = new String[]{
            "req_Code",
            "req_Description",
            "req_RequestType",
            "req_ResponseType",
            "rei_Image",
            "Status",
            "cust_id",
            "req_Remarks",
            "req_ResponseImage",
            "CreatedDate",
            "req_ArResponseType",//10
            "ArStatus" //11

    };

    //Setting PHP Constants
    public static final String settingPHP = "p_user_Settings.php";
    public static final String settingTag = "settings";
    public static final String[] settingRequestKeys = new String[]{
            "rot_ID",
            "datakey"
    };
    public static final String[] settingJson = new String[]{
            "rot_IsUnload",//0 Good Return End Stock
            "usr_IsTrackingNeeded",//1
            "usr_TrackingDuration",//2
            "rot_AllowSetlmntDiscrepancy",//3
            "EnforceJP",//4
            "rot_EnableOdometer",//5
            "IsRoutineCheck",//6
            "EnableloadinSign",//7
            "EnableloadTransferSign",//8
            "EnableLoadOutSign",//9
            "EnableSuggestedLODReq",//10

            "rot_isLoadInEdit",//11
            "rot_isLoadOutEdit",//12
            "isLoadOutExcessAllow",//13
            "rot_Settlement",//14
            "EnableLoadRejection",//15
            "EnableOptCreation",//16
            "rot_IsEndorsementEnabled",//17
            "rot_ReturnType",//18
            "PrintMode",//19
            "Supervisor",//20

            "Mobile",//21
            "InventoryOutMode",//22
            "CusTransOutMode",//23
            "AltRotCode",//24
            "rot_InvTrans",//25
            "rot_CusTrans",//26
            "rot_MerchTrans",//27
            "MerchTransName",//28
            "VanstockExcessAllow",//29
            "NonvanstockAllow",//30

            "BadReturnUnload",//31 Bad Return End Stock
            "rot_OpnRtnImg",//32
            "rot_RestrictedRtnImg",//33
            "rot_ScheduledRtnImg",//34
            "rot_RestrictedRtnApproval",//35
            "rot_OpenRtnApproval",//36
            "rot_IsSystemStkEnable",//37
            "rot_Type",//38
            "FieldServiceTrans",//39
            "ProductiveVisit",//40

            "rot_IsLoadTransApprvlEnable",//41
            "EnforceScheduledVisit",//42
            "EnforceJourneyPlanSeq",//43
            "GRImage",//44
            "GRImage_Mandatory",//45
            "BRImage_Mandatory",//46
            "WeekEnd_Days",//47
            "VanToVan_Approval",//48
            "rot_EnableKPIAstTracking",//49
            "rot_EnableKPIServReq",//50

            "EnablePettyCash",//51
            "IsVehicleNo_Mand",//52
            "rot_HelperMand",//53
            "rot_SettlementFrom",//54
            "ARManualAlloc",//55
            "rot_EnforceNotification",//56
            "rot_EnableInvReconfApproval",//57
            "IsBankUpdate",//58
            "rot_EnableFutureExpDel",//59
            "rot_SetlmntVarLimit",//60

            "rot_EnableCouponLeaf",//61
            "PettyCashLimit",//62
            "rot_KPISettings",//63
            "rot_OverrideOnline",//64
            "rot_EnableMultipleUOM",//65
            "rot_AllowZeroItemPricing", //66
            "rot_CustomerExitEnforce",//67
            "rot_VanStockChecking",  // 68
            "rot_EnddayLogfileUpload", //69
            "rot_PrinterType",//70

            "rot_EnableProcessVerification",//71
            "rot_BatchAutoAllocation",//72
            "rot_EnableRevertRequest",//73
            "rot_BatchAutoAllocationEdit",//74
            "rot_EnableCalenderView",//75
            "rot_EnableLogoutafterendday",//76
            "rot_EnableDeviceIDApproval",//77
            "rot_InvoicePrefix",//78
            "rot_OrderPrefix",//79
            "rot_GDReturnPrefix",//80

            "rot_BDReturnPrefix",//81
            "rot_ARPrefix",//82
            "rot_AdvancePrefix",//83
            "rot_EnableBatchItemEditApproval",//84
            "rot_ImportDatabase",//85
            "rot_HomeScreenSettings",//86
            "rot_GDBDReturnPrefix",//87
            "rot_WSDuration",//88
            "rot_EnableOutletMapping"//89

    };

    //OpportunityHeader Php Constants
    public static final String OpportunityHeaderPHP = "p_user_SelOpportunityHeader.php";
    public static final String OpportunityHeaderTag = "OpportunityHeader";
    public static final String[] OpportunityHeaderRequestKeys = new String[]{
            "udpID",
            "datakey"
    };
    public static final String[] OpportunityHeaderJson = new String[]{
            "opt_ID",
            "opt_Code",
            "opt_Name",//2
            "Date",
            "Time",
            "opt_ArabicName"//5

    };

    //OpportunityDetail Php Constants
    public static final String OpportunityDetailPHP = "p_user_SelOpportunityDetail.php";
    public static final String OpportunityDetailTag = "OpportunityDetail";
    public static final String[] OpportunityDetailRequestKeys = new String[]{
            "opt_ID",
            "datakey"
    };
    public static final String[] OpportunityDetailJson = new String[]{
            "opt_ID",
            "Code",
            "Name",
            "Address",
            "Email",
            "Phone",
            "GeoCode",
            "IsVATEnabled",
            "ShortName",
            "are_Name",
            "cls_Name",
            "opt_WhatsappNum"
    };

    //OpportunityDocuments Php Constants
    public static final String OpportunityDocumentsPHP = "p_user_SelOpportunityDocuments.php";
    public static final String OpportunityDocumentsTag = "OpportunityDocuments";
    public static final String[] OpportunityDocumentsRequestKeys = new String[]{
            "opt_ID",
            "datakey"
    };
    public static final String[] OpportunityDocumentsJson = new String[]{
            "opd_ID",
            "opd_DocName",
            "opd_DocPath",
            "opd_FromDate",
            "opd_ToDate",
            "DocType"
    };
    //Endorsement Status Payment
    public static final String SelEndorsementStatusPHP = "p_user_SelEndorsement.php";
    public static final String SelEndorsementStatusTag = "SelEndorsementStatus";
    public static final String[] SelEndorsementStatusRequestKeys = new String[]{
            "udp_ID",
            "datakey"
    };
    public static final String[] SelEndorsementStatusJson = new String[]{
            "udp_EndorsementStatus",
            "udp_EndorsementBy",
            "udp_EndorsementTime"

    };
// VantovanTransferPhP


    //vantovan headerphp

    public static final String transferInHeaderPHP = "p_user_SelVanToVanTransferInHeader.php";
    public static final String transferInHeader_outTag = "VanToVanTransferoutHeader";
    public static final String transferInHeaderTag = "VanToVanTransferInHeader";
    public static final String[] transferInHeaderKeys = new String[]{
            "rot_ID",
            "datakey"
    };

    public static final String[] transferInHeaderJson = new String[]{
            "TransID",
            "CreatedDate",
            "Status",
            "Route",
            "Route Code",
            "HeaderID"
    };

    //vantovan InDetailphp

    public static final String transferInDetailPHP = "p_SelVanToVanTransferInDetail.php";
    public static final String transferInDetailTag = "VanToVanTransferInDetail";
    public static final String[] transferInDetailKeys = new String[]{
            "HeaderID",
            "datakey"
    };


    public static final String[] transferInDetailJson = new String[]{
            "ItemID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty"
    };
    //TransferOutStatus Php Constants
    public static final String TransferOutStatusFlagPHP = "p_SelVantoVanCurrentStatus.php";
    public static final String TransferOutStatusFlagTag = "StatusFlagTransferOut";
    public static final String[] TransferOutStatusFlagRequestKeys = new String[]{
            "TransID",
            "datakey"
    };
    public static final String[] TransferOutStatusFlagJson = new String[]{
            "Status"
    };

    //vantovan statusphp

    public static final String vanToVanCurrentStatusPHP = "p_SelVantoVanCurrentStatus.php";
    public static final String vanToVanCurrentStatusTag = "VanToVanCurrentStatus";
    public static final String[] vanToVanCurrentStatusKeys = new String[]{
            "TransID",
            "datakey"
    };

    public static final String[] vanToVanCurrentStatusJson = new String[]{
            "Status"
    };


    /// Insert Transferin Php Constants
    public static final String InsTransferInPHP = "p_InsVanToVanConfirmation.php";
    public static final String InsTransferInTag = "InsTransferIn";
    public static final String[] InsTransferInRequestKeys = new String[]{
            "TransID",
            "XMLdata",
            "DateTime",
            "datakey",
            "XMLBatchData"
    };
    public static final String[] InsTransferInJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //TransferInReject Php Constants
    public static final String TransferInRejectPHP = "p_user_UpdateVanToVanStatus.php";
    public static final String TransferInRejectTag = "cancelTransferOut";
    public static final String[] TransferInRejectRequestKeys = new String[]{
            "TransID",
            "Status",
            "udp_ID",
            "DateTime",
            "datakey"
    };
    public static final String[] TransferInRejectJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //vantovantransferin complt
    public static final String vanToVanTransferCompletedDetailPHP = "p_SelVanToVanTransferDetail.php";
    public static final String vanToVanTransferCompletedDetailTag = "VanToVanTransferReConfirmDetail";
    public static final String[] vanToVanTransferCompletedDetailKeys = new String[]{
            "TransID",
            "datakey"
    };

    public static final String[] vanToVanTransferCompletedDetailJson = new String[]{
            "ItemID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "ConfirmHUOM",
            "ConfirmHQty",
            "ConfirmLUOM",
            "ConfirmLQty",
            "AdjHQty",
            "AdjLQty"
    };


    // select route php for van to van
    public static final String selRoutePHP = "p_user_SelRoutes.php";
    public static final String selRouteTag = "SelRoutesData";
    public static final String[] selRouteKeys = new String[]{
            "rotID",
            "datakey"
    };

    public static final String[] selRouteJson = new String[]{
            "rot_ID",
            "rot_Code",
            "rot_Name"
    };
    ///TransferOutDetail Php Constants
    public static final String TransferOutTransferDetailPHP = "p_SelVanToVanTransferDetail.php";
    public static final String TransferOutTransferDetailTag = "TransferOutTransferDetail";
    public static final String[] TransferOutTransferDetailRequestKeys = new String[]{
            "TransID",
            "datakey"
    };
    public static final String[] TransferOutTransferDetailJson = new String[]{
            "ItemID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "ConfirmHUOM",
            "ConfirmHQty",
            "ConfirmLUOM",
            "ConfirmLQty",
            "AdjHQty",
            "AdjLQty"
    };

    /// Insert TransferOut Php Constants
    public static final String InsTransferOutPHP = "p_InsVanToVan.php";
    public static final String InsTransferOutTag = "InsTransferOut";
    public static final String[] InsTransferOutRequestKeys = new String[]{
            "TransID",
            "FromRot",
            "ToRot",
            "XMLData",
            "udp_ID",
            "CreatedDate",
            "datakey",
            "isApproval",
            "XMLBatchData",
            "UserID",
            "CompanyCode"
    };
    public static final String[] InsTransferOutJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "TransID"
    };
    //TransferOutCancel Php Constants
    public static final String TransferOutCancelPHP = "p_user_UpdateVanToVanStatus.php";
    public static final String TransferOutCancelTag = "cancelTransferOut";
    public static final String[] TransferOutCancelRequestKeys = new String[]{
            "TransID",
            "Status",
            "udp_ID",
            "DateTime",
            "datakey"
    };
    public static final String[] TransferOutCancelJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //TransferOutreconfirm/cancel Php Constants
    public static final String TransferOutReconfirmPHP = "p_user_UpdateVanToVanStatus.php";
    public static final String TransferOutReconfirmTag = "ReconfirmTransferOut";
    public static final String[] TransferOutReconfirmRequestKeys = new String[]{
            "TransID",
            "Status",
            "udp_ID",
            "DateTime",
            "datakey"
    };
    public static final String[] TransferOutReconfirmJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //display agreement Count Php Constants
    public static final String displayAgreementCountPHP = "p_user_KPI_DisplayAgreementCount.php";
    public static final String displayAgreementCountTag = "displayAgreementCount";
    public static final String[] displayAgreementCountRequestKeys = new String[]{
            "dag_dph_ID",
            "datakey"
    };
    public static final String[] displayAgreementCountJson = new String[]{
            "dagCount"
    };
    //display agreement History Php Constants
    public static final String displayAgreementHistoryKPIPHP = "p_user_KPI_DisplayAgreementHistory.php";
    public static final String displayAgreementHistoryKPITag = "displayAgreementHistoryKPI";
    public static final String[] displayAgreementHistoryRequestKPIKeys = new String[]{
            "dag_dph_ID",
            "datakey"
    };
    public static final String[] displayAgreementHistoryKPIJson = new String[]{
            "dag_Number",
            "dag_ID",
            "Stats",
            "ArabicStatus",
            "agt_Name",
            "agt_ArabicName",
            "period",
            "dag_cus_ID",
            "cus_Code",
            "cus_Name",
            "cus_NameArabic"
    };

    public static final String selAgreementDetailKPIPHP = "p_user_KPI_DisplayAgreementDetail";
    public static final String selAgreementDetailKPITag = "selAgreementDetailKpi";
    public static final String[] selAgreementDetailRequestKPIKeys = new String[]{
            "dag_ID",
            "datakey"
    };
    public static final String[] selAgreementDetailKPIJson = new String[]{
            "agt_Name",
            "agt_ArabicName",
            "act_Name",
            "act_NameArabic",
            "asc_Name",
            "asc_ArabicName",
            "brd_Name",
            "brd_NameArabic",
            "ago_Name",
            "ago_ArabicName",
            "StartDate",
            "EndDate",
            "apt_Name",
            "apt_ArabicName",
            "dag_TotalAmount",
            "dag_MonthlyAmount",
            "dag_Image",
            "dag_Attachment",
            "dag_Remarks"


    };


    public static final String ScheduledReturnPHP = "Return/GetReturnRequest";
    public static final String ScheduledReturnTag = "ScheduledReturn";
    public static final String[] ScheduledReturnRequestKeys = new String[]{
            "rot_ID",
            "UserId"
    };
    public static final String[] ScheduledReturnJson = new String[]{
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "RequestDetail",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType"
    };


    public static final String DraftPHP = "Order/GetDraftOrder";
    public static final String DraftTag = "GetDraftOrder";
    public static final String[] DraftKeys = new String[]{
            "rot_ID"
    };
    public static final String[] DraftJson = new String[]{
            "ord_ID", //0
            "OrderID",//1
            "date",//2
            "OrderDetail",//3
            "rot_ID",//4
            "cus_ID",//5
            "SubTotal",//6
            "VAT",//7
            "GrandTotal",//8
            "ExpectedDelDate",//9
            "PayMode",//10
            "Discount",//11
            "SubTotalWODiscount",//12
            "Status",//13
            "Time"
    };

    public static final String DocumentsPHP = "Master/GetCustomerDocuments";
    public static final String DocumentsTag = "DraftTag";
    public static final String[] DocumentsKeys = new String[]{
            "CusID"
    };
    public static final String[] DocumentsJson = new String[]{
            "DocName", //0
            "DocUrl",//1
            "FromDate",//2
            "EndDate",//3
    };
//    public static final String ScheduledReturnPHP = "Return/GetReturnRequest";
//    public static final String ScheduledReturnTag = "ScheduledReturn";
//    public static final String[] ScheduledReturnRequestKeys = new String[]{
//            "rot_ID",
//            "UserId"
//    };
//    public static final String[] ScheduledReturnJson = new String[]{
//            "inv_ID",
//            "RequestNumber",
//            "date",
//            "RequestDetail",
//            "cus_ID",
//            "Request_ID",
//            "inv_ID"
//    };


    public static final String GetReturnApprovalStatusDetailPHP = "Return/GetRetrunApprovalStatus";
    public static final String GetReturnApprovalStatusDetailTag = "GetReturnApprovalStatusDetail";
    public static final String[] GetReturnApprovalStatusDetailKeys = new String[]{
            "ReturnID",
            "UserId",
    };
    public static final String[] GetReturnApprovalStatusDetailJson = new String[]{
//            "ApprovalReason",
            "ApprovalStatus",
            "Products"
    };


    public static final String PostReturnRequestApprovalPHP = "Return/PostReturnRequestApproval";
    public static final String PostReturnRequestApprovalTag = "PostReturnRequestApproval";
    public static final String[] PostReturnRequestApprovalKeys = new String[]{

            "ReturnID" ,
            "UserId",
            "Status",
            "JSONString", // =>ItemId, HigherUOM ,HigherQty ,LowerUOM, LowerQty ,ReasonId
            "udpID",
            "rotID",
            "ReqID",// =>only for with invoices,other wise send 0, sequence number
            "ReturnType",//=>GR/BR
            "ReturnMode", // =>WI/WOI  (with invoice/without invoice)
            "cus_ID",
            "JsonBatch",
            "CompanyCode",
            "CseId"

    };
    public static final String[] PostReturnRequestApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransID"
    };

    public static final String PostOpenReturnApprovalPHP = "Return/PostOpenReturnApproval";
    public static final String PostOpenReturnApprovalTag = "PostReturnRequestApproval";
    public static final String[] PostOpenReturnApprovalKeys = new String[]{
            "UserId",
            "udpID",
            "rotID",
            "Type",
            "JSONString",
            "InvoiceNumber"

    };
    public static final String[] PostOpenReturnApprovalJson = new String[]{
            "Mode",
            "Status"
    };


    public static final String GetReturnApprovalStatusPHP = "Return/GetReturnApprovalHeaderStatus";
    public static final String GetReturnApprovalStatusTag = "GetReturnApprovalStatus";
    public static final String[] GetReturnApprovalStatusKeys = new String[]{
            "ReturnID",
            "UserId"
    };
    public static final String[] GetReturnApprovalStatusJson = new String[]{
            "ApprovalStatus",
            "HeaderId"
    };

    public static final String GetReturnApprovalItemStatusPHP = "Return/GetRetrunApprovalStatus";
    public static final String GetReturnApprovalItemStatusTag = "GetReturnApprovalItemStatus";
    public static final String[] GetReturnApprovalItemStatusKeys = new String[]{
            "ReturnID",
            "UserId"
    };
    public static final String[] GetReturnApprovalItemStatusJson = new String[]{
            "ApprovalStatus",
            "Products",
            "ReasonID",
            "InvoiceID"
    };

    public static final String GetOpenReturnApprovalStatusPHP = "Return/GetOpenReturnApprovalStatus";
    public static final String GetOpenReturnApprovalStatusTag = "GetOpenReturnApprovalStatus";
    public static final String[] GetOpenReturnApprovalStatusKeys = new String[]{
            "InvoiceNumber"
    };
    public static final String[] GetOpenReturnApprovalStatusJson = new String[]{
            "ApprovalStatus"
    };


    // inside Customer file insertion Constants
    public static final String insCusDocumentPHP = "p_user_InsertCusDocuments.php";
    public static final String insCusDocumentTag = "insCusDocument";
    public static final String[] insCusDocumentRequestKeys = new String[]{
            "cusID",
            "DocName",
            "FromDate",
            "ToDate"
    };
    public static final String[] insCusDocumentJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    public static final String assetHeaderPHP = "Service/GetServiceAsset";
    public static final String assetHeaderTag = "GetServiceAsset";
    public static final String[] assetHeaderRequestKeys = new String[]{
            "rotID"
    };
    public static final String[] assetHeaderJson = new String[]{
            "SerAssetID",
            "SerAssetName",
            "SerAssetCode",
            "ast_Name",
            "ast_Planogram",
            "cus_ID",
            "ast_Capacity",
            "ast_ID",
            "SerAssetMandColumns"
    };
    public static final String InsServiceAssetTrackingPHP = "p_user_InsServiceAssetTracking.php";
    public static final String InsServiceAssetTrackingTag = "InsServiceAssetTracking";
    public static final String[] InsServiceAssetTrackingKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "ServiceAssetID",
            "image",
            "CreatedDate"
    };
    public static final String[] InsServiceAssetTrackingJson = new String[]{
            "flag",
            "Response"
    };

    public static final String GetServiceRequestsPHP = "Service/GetServiceRequests";
    public static final String GetServiceRequestsTag = "GetServiceRequests";
    public static final String[] GetServiceRequestsKeys = new String[]{
            "rotID",
    };
    public static final String[] GetServiceRequestsJson = new String[]{
            "AssetID",
            "AssetName",
            "AssetCode",
            "Complaint",
            "Remarks",
            "cus_ID",
            "Images",
            "AssetMandColumns",
            "Status",
            "CreatedDate",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "TroubleShoots",
            "AssignedRotID",
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "CreatedTime",
            "AssetTypeID",
            "ComplaintID",
            "AssetTypeCode",
            "RequestID",
            "SerialNum",
            "ComplaintType"

    };

    public static final String GetComplaintsPHP = "Service/GetComplaints";
    public static final String GetComplaintsTag = "GetComplaints";
    public static final String[] GetComplaintsKeys = new String[]{

    };
    public static final String[] GetComplaintsJson = new String[]{
            "ComplaintID",
            "ComplaintCode",
            "ComplaintName"

    };
    public static final String GetComplaintTypePHP = "Service/GetComplaintType";
    public static final String GetComplaintTypeTag = "GetComplaintType";
    public static final String[] GetComplaintTypeKeys = new String[]{

    };
    public static final String[] GetComplaintTypeJson = new String[]{
            "CTypeID",
            "CTypeCode",
            "CTypeName",
            "CTypeArName"

    };
// schedule return request completed list header

    public static final String GetActionTakenScheduleRtnDataPHP = "Return/GetActionTakenScheduleRtnData";
    public static final String GetActionTakenScheduleRtnDataTag = "GetActionTakenScheduleRtnData";
    public static final String[] GetActionTakenScheduleRtnDataKeys = new String[]{
            "rot_ID",
            "UserId"
    };
    public static final String[] GetActionTakenScheduleRtnDataJson = new String[]{
            "RequestID",
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType",
            "SubTotal",
            "Vat",
            "Total",
            "Status"
    };

    // schedule return request completed list detail

    public static final String GetActionTakenScheduleRtnDetailPHP = "Return/GetActionTakenScheduleRtnDetail";
    public static final String GetActionTakenScheduleRtnDetailTag = "GetActionTakenScheduleRtnData";
    public static final String[] GetActionTakenScheduleRtnDetailKeys = new String[]{
            "RequestID"
    };
    public static final String[] GetActionTakenScheduleRtnDetailJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",
            "prd_code",
            "prd_LongDesc",
            "prd_cat_id",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "prd_LongDescArabic",
            "prd_Image",
            "InvoiceNumber",
            "inv_ID",
            "Image",
            "Reason",
            "Status"
    };

    public static final String InsServiceRequestPHP = "Service/InsServiceRequest";
    public static final String InsServiceRequestTag = "InsServiceRequest";
    public static final String[] InsServiceRequestRequestKeys = new String[]{
            "AssetID",
            "ComplaintID",
            "Remarks",
            "cusID",
            "udpID",
            "cseID",
            "RequestCode",
            "ComplaintTitle",
            "AssetMasterID",
            "CompanyCode"

    };

    public static final String[] InsServiceRequestJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    public static final String PostServiceRequestImagePHP = "Service/PostServiceRequestImage";
    public static final String PostServiceRequestImageTag = "PostServiceRequestImage";
    public static final String[] PostServiceRequestImageRequestKeys = new String[]{
            "ReqCode",
            "ImageType"

    };

    public static final String[] PostServiceRequestImageJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    // Bad return image upload

    public static final String BadReturnImagesPHP = "AppService/BadReturnImages";
    public static final String BadReturnImagesTag = "PostServiceRequestImage";
    public static final String[] BadReturnImagesRequestKeys = new String[]{
            "TrnNo",
            "prdID",
            "Attachment"

    };

    public static final String[] BadReturnImagesJson = new String[]{
            "Mode",
            "Status"
    };
    public static final String PostServiceJobImagePHP = "Service/PostServiceJobImage";
    public static final String PostServiceJobImageTag = "PostServiceJobImage";
    public static final String[] PostServiceJobImageRequestKeys = new String[]{
            "JobID",
            "udpID",
            "ImageType"

    };

    public static final String[] PostServiceJobImageJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    public static final String InsAsstRemovePHP = "AssetAddRequest/InsAssetRemovalReq";
    public static final String InsAsstRemoveTag = "InsAssetRemovalReq";
    public static final String[] InsAsstRemoveKeys = new String[]{
            "AssetTypeID",
            "ReasonID",
            "Remarks",
            "AssetID",
            "CusID",
            "UserID",
            "rotId",
            "AssetUniqueID",
            "AssetMasterID",
            "udpID",
            "IsImage",
            "cse_ID",
            "CompanyCode"


    };

    public static final String[] InsAsstRemoveJson = new String[]{
            "res",
            "Des"
    };


    public static final String InsAsstAddPHP = "AssetAddRequest/InsAssetAddRequest";
    public static final String InsAsstAddTag = "InsAssetAddRequest";
    public static final String[] InsAsstAddKeys = new String[]{
            "AssetTypeID",
            "SerialNo",
            "AssetName",
            "ReasonID",
            "Remarks",
            "UdpID",
            "CusID",
            "UserID",
            "rotId",
            "cse_ID",
            "CompanyCode",
            "ExpStartDate",
            "ExpEndDate"


    };

    public static final String[] InsAsstAddJson = new String[]{
            "res",
            "Des"
    };


    public static final String GetServiceJobsPHP = "Service/GetServiceJobs";
    public static final String GetServiceJobsTag = "GetServiceJobs";
    public static final String[] GetServiceJobsKeys = new String[]{
            "rotID"
    };

    public static final String[] GetServiceJobsJson = new String[]{
            "ReqID",//0
            "RequestID",
            "AssetID",
            "AssetName",
            "AssetCode",
            "SerialNo",
            "ComplaintTypeID",
            "ComplaintType",//7
            "Remarks",//8
            "cus_ID",
            "Images",//10
            "Status",
            "CreatedDate",
            "ComplaintTitle",//13
            "jobID",
            "jobNumber",
            "ScheduledDate",
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualStartTime",
            "ActualEndTime",
            "ExpectedDuration",
            "ActualDuration",
            "BackendInstruction",
            "AssetArName",//24
            "ArStatus",//25
            "AssetArCode",//26
            "ArComplaintType",//27
            "ArRemarks",//28
            "ArComplaintTitle",//29
            "ArSerialNo",//30
            "TotalRequiredParts"//31
    };

    public static final String GetServiceQuestionsPHP = "Service/GetServiceQuestions";
    public static final String GetServiceQuestionsTag = "GetServiceQuestions";
    public static final String[] GetServiceQuestionsKeys = new String[]{
            "rotID"
    };

    public static final String[] GetServiceQuestionsJson = new String[]{
            "cus_ID",
            "AssetID",
            "AssetName",
            "QID",
            "Question",
            "Comments",
            "QOrder",
            "QType",
            "IsMandatory",
            "Answer",
            "AOrder",
            "IsAnswer",
            "AID"
    };

//    public static final String InsServiceJobPHP = "p_user_ResolveServiceJob.php";
//    public static final String InsServiceJobTag = "p_user_ResolveServiceJob";
//    public static final String[] InsServiceJobKeys = new String[]{
//            "datakey",
//            "cusID",
//            "userID",
//            "udpID",
//            "reqID",
//            "cse_ID",
//            "CreatedDate",
//            "JsonValue"
//
//    };
//
//    public static final String[] InsServiceJobJson = new String[]{
//            "flag",
//            "Response"
//
//    };

    //Upload image PHP Constants
    public static final String SettlementImgPHP = "Invoice/InsSettlementImg";
    public static final String SettlementImgImageTag = "SettlementImg";
    public static final String[] SettlementImgImageRequestKeys = new String[]{
            "udpID",
            "usrID",
            "rotID",
            "Remarks"
    };
    public static final String[] SettlementImgImageJson = new String[]{
            "Mode",
            "Status"
    };   //Upload image PHP Constants
    public static final String PettyCashImgPHP = "InsSettlementPettyCashImg";
    public static final String PettyCashImgImageTag = "SettlementImg";
    public static final String[] PettyCashImgImageRequestKeys = new String[]{
            "udpID",
            "Desc",
            "PettyCash"
    };
    public static final String[] PettyCashImgImageJson = new String[]{
            "Mode",
            "Status"
    };

    /// Insert InventoryReconfirmation Php Constants
    public static final String InsInventoryReconfirmationPHP = "Inventory/PostInventoryReconfirmation";
    public static final String InsInventoryReconfirmationTag = "InventoryReconfirmation";
    public static final String[] InsInventoryReconfirmationRequestKeys = new String[]{
            "TransID",
            "CreatedDate",
            "RotID",
            "UsrID",
            "UdpID",
            "Json",
            "JsonBatch",
            "CompanyCode"
    };
    public static final String[] InsInventoryReconfirmationJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    public static final String AssetTypePHP = "Service/GetAssetType";
    public static final String AssetTypeTag = "GetAssetType";
    public static final String[] AssetTypeKeys = new String[]{

    };
    public static final String[] AssetTypeJson = new String[]{
            "AssetTypeID",
            "AssetTypeCode",
            "AssetTypeName",
            "cusID",
            "cusCode",
            "cusName",
            "AssetTypeArName"


    };

    public static final String AllAssetTypePHP = "Service/GetAllAssetType";
    public static final String AllAssetTypeTag = "GetAllAssetType";
    public static final String[] AllAssetTypeKeys = new String[]{

    };
    public static final String[] AllAssetTypeJson = new String[]{
            "AssetTypeID",
            "AssetTypeCode",
            "AssetTypeName",
            "AssetTypeArName"

    };
    public static final String InsServiceForApprovalPHP = "Service/InsServiceForApproval";
    public static final String InsServiceForApprovalTag = "InsServiceForApproval";
    public static final String[] InsServiceForApprovalKeys = new String[]{
            "usrID",
            "udpID",
            "rotID",
            "ReqID",
            "ApprovalDetail",
            "Date",
            "cusID",
            "JobID",
            "Total",
            "Discount",
            "SubTotal",
            "VAT",
            "GrandTotal",
            "CompanyCode",
            "ApprovalFSCDetail"

    };
    public static final String[] InsServiceForApprovalJson = new String[]{
            "Res",
            "status"


    };
    public static final String GetServiceApprovalStatusPHP = "Service/GetServiceApprovalStatus";
    public static final String GetServiceApprovalStatusTag = "GetServiceApprovalStatus";
    public static final String[] GetServiceApprovalStatusKeys = new String[]{
            "ReqID",
            "usrID",
            "cusID",
            "udpID",
            "JobID"

    };
    public static final String[] GetServiceApprovalStatusJson = new String[]{
            "ApprovalStatus",
            "HeaderId"


    };
    public static final String GetServiceTroubleShootsPHP = "GetServiceTroubleShoots";
    public static final String GetServiceTroubleShootsTag = "GetServiceTroubleShoots";
    public static final String[] GetServiceTroubleShootsKeys = new String[]{

    };
    public static final String[] GetServiceTroubleShootsJson = new String[]{
            "TroubleShootID",
            "TroubleShootName"
    };

    public static final String GetServiceRequestsDetailPHP = "Service/GetServiceRequestsDetail";
    public static final String GetServiceRequestsDetailTag = "GetServiceRequestsDetail";
    public static final String[] GetServiceRequestsDetailKeys = new String[]{
            "ReqCode",
            "Status"
    };
    public static final String[] GetServiceRequestsDetailJson = new String[]{
            "RespondedDate",
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "AssignedToDate",
            "snr_TroubleShoots",
            "AssignedArRotName"//6
    };
    public static final String InsServiceJobPHP = "Service/InsServiceReqstActionTaken";
    public static final String InsServiceJobTag = "InsServiceReqstActionTaken";
    public static final String[] InsServiceJobKeys = new String[]{
            "cusID",
            "userID",
            "udpID",
            "reqID",
            "cse_ID",
            "CreatedDate",
            "JsonValue",
            "Remarks",
            "Status",
            "RequiredParts",
            "jobID",
            "ActionType",
            "ActualStartTime",
            "ActualEndTime"


    };
    public static final String[] InsServiceJobJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    public static final String InsInvoiceServiceJobPHP = "p_user_InsJobInvoice.php";
   // public static final String InsInvoiceServiceJobPHP = "SFAInventory/InsJobInvoice";
    public static final String InsInvoiceServiceJobTag = "InsInvoiceServiceJob";
    public static final String[] InsInvoiceServiceJobKeys = new String[]{
            "sal_cus_ID",
            "sal_Remarks",
            "sal_rot_ID",
            "sal_usr_ID",
            "CreatedDate",
            "XMLdata",
            "sal_number",
            "sal_SubTotal",
            "sal_VAT",
            "sal_Platform",
            "sal_cse_ID",
            "sal_udp_ID",
            "CreationMode",
            "GeoCode",
            "GeoCodeName",
            "sal_SalesAmount",
            "sal_InvoiceAmount",
            "sal_TotalPaidAmount",
            "inv_PayType",
            "sal_Signature",
            "inv_Discount",
            "inv_SubTotal_WO_Discount",
            "OrderID",
            "PayMode",
            "Reciept",
            "JobID",
            "FSCXML",
            "XMLApprovalID",
            "datakey"

    };
    public static final String[] InsInvoiceServiceJobJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    public static final String GetServiceJobPreviousDetailPHP = "Service/GetServiceFields";
    public static final String GetServiceJobPreviousDetailTag = "GetRequestsDetail";
    public static final String[] GetServiceJobPreviousDetailKeys = new String[]{
            "ServiceReqID"
    };
    public static final String[] GetServiceJobPreviousDetailJson = new String[]{
            "Asset",//0
            "Date",
            "Complaint",//2
            "ServiceReqRemarks",
            "ServiceReqImages",
            "TroubleShoots",//5
            "RespondedDate",
            "Status",
            "SerialNum",
            "ComplaintType",//9
            "ScheduledDate",//10
            "JobHeader",//11
            "ArAsset",//12
            "ArComplaint",//13
            "ArServiceReqRemarks",//14
            "ArComplaintType"//15
//            "Asset",
//            "Date",
//            "Complaint",
//            "ServiceReqRemarks",
//            "ServiceReqImages",
//            "TroubleShoots",
//            "RespondedDate",
//            "Status",
//            "SerialNum",
//            "ComplaintType",
//            "JobHeader"
    };

    public static final String[] GetServiceJobDetailJson = new String[]{
            "JobID",//0
            "JobNumber",
            "Asset",
            "Date",
            "JobStatus",
            "JobType",//5
            "Duration",
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualStartTime",
            "ActualEndTime",//10
            "ScheduledDate",
            "ActualDuration",//12
            "SerialNum",
            "cusCode",
            "cusName",
            "BackndRemark",
            "ArJobStatus",
            "ArcusName",
            "ArAsset"
    };

    public static final String GetServiceJobDetailPHP = "Service/GetServiceJobDetails";
    public static final String GetServiceJobDetailTag = "ServiceJobDetails";
    public static final String[] GetServiceJobDetailKeys = new String[]{
            "JobID"
    };
    public static final String[] GetServiceJobDetailJsonn = new String[]{
//            "AssignedRotCode",
//            "AssignedRotName",
//            "AssignedDate",
//            "AssignedToDate",
//            "sjh_ActionType",
//            "ActionTakenDate",
//            "Status",
//            "JobDetails"
            "AssignedRotCode",//0
            "AssignedRotName",
            "AssignedDate",
            "AssignedToDate",
            "sjh_ActionType",
            "ActionTakenDate",//5
            "Status",
            "ActualStartTime",
            "ActualEndTime",
            "EstimateStartTime",
            "EstimateEndTime",
            "JobDetails"//11
    };

    public static final String[] GetServiceJobDetailACTJson = new String[]{
            "Question",
            "Answer",
            "Type",
            "Remarks",
            "ArQuestion",
            "ArAnswer",
            "ArRemarks"
    };

    public static final String GetServiceJobRequiredPartsPHP = "Service/GetRequiredParts";
    public static final String GetServiceJobRequiredPartsTag = "ServiceJobRequiredPartsDetails";
    public static final String[] GetServiceJobRequiredPartsKeys = new String[]{
            "JobID"
    };
    public static final String[] GetServiceJobRequiredPartsJson = new String[]{
            "ServiceJobID",
            "prd_ID",
            "prd_Code",
            "prd_Name",//3
            "UOM",
            "Qty",
            "CreatedDate",
            "Remarks",
            "CategoryID",
            "BrandID",
            "prd_ArName"//10

    };
    public static final String GetServiceRequestsResolvedPHP = "Service/GetServiceRequestsResolved";
    public static final String GetServiceRequestsResolvedTag = "GetServiceRequestsResolved";
    public static final String[] GetServiceRequestsResolvedKeys = new String[]{
            "rotID",
            "AssetID",
            "AssetSerialNum",
            "FromDate",
            "ToDate",
            "cusID"

    };
    public static final String[] GetServiceRequestsResolvedJson = new String[]{
            "AssetID",//0
            "AssetName",
            "AssetCode",
            "Complaint",
            "Remarks",
            "cus_ID",//5
            "Images",
            "AssetMandColumns",
            "Status",
            "CreatedDate",
            "RespondedOn",//10
            "RequestCode",
            "AssetType",
            "TroubleShoots",
            "AssignedRotID",
            "AssignedRotCode",//15
            "AssignedRotName",
            "AssignedDate",
            "CreatedTime",//18
            "AssetTypeID",
            "ComplaintID",//20
            "AssetTypeCode",
            "RequestID",
            "SerialNum",
            "ComplaintType",//24
            "ResolvedDate",
            "ResolvedTime",
            "cus_Code",
            "cus_Name"
    };
    public static final String GetAssetTypeForResolvedPHP = "Service/GetAssetTypeForResolved";
    public static final String GetAssetTypeForResolvedTag = "GetAssetTypeForResolved";
    public static final String[] GetAssetTypeForResolvedKeys = new String[]{
            "rotID"


    };
    public static final String[] GetAssetTypeForResolvedJson = new String[]{
            "AssetTypeID",
            "AssetTypeCode",
            "AssetTypeName"

    };

    public static final String GetAssetSerialNumForResolvedPHP = "Service/GetAssetSerialNumForResolved";
    public static final String GetAssetSerialNumForResolvedTag = "GetAssetSerialNumForResolved";
    public static final String[] GetAssetSerialNumForResolvedKeys = new String[]{
            "rotID",
            "AssetTypeID"


    };
    public static final String[] GetAssetSerialNumForResolvedJson = new String[]{
            "AssetSerialID",
            "AssetSerialCode",
            "AssetSerialName"

    };


    public static final String GetServiceRequestPreviousHeaderPHP = "Service/GetServiceJobHeader";
    public static final String GetServiceRequestPreviousHeaderTag = "GetRequestsHeader";
    public static final String[] GetServiceRequestPreviousHeaderKeys = new String[]{
            "ServiceReqID"
    };
    public static final String[] GetServiceRequestPreviousHeaderJson = new String[]{
            "Asset",//0
            "Date",
            "Complaint",
            "ServiceReqRemarks",
            "ServiceReqImages",
            "TroubleShoots",//5
            "RespondedDate",
            "Status",
            "SerialNum",
            "ComplaintType",
            "ScheduledDate",//10
            "ReqstCode",
            "CompletedOn",
            "JobHeader",//13
            "ArComplaint",//14
            "ArServiceReqRemarks",//15
            "ArAsset",//16
            "ArComplaintType",//17
    };

    public static final String[] GetServiceRequesttPreviousHeaderJson = new String[]{
            "JobID",//0
            "JobNumber",
            "Asset",
            "Date",
            "JobStatus",//4
            "JobType",//5
            "Duration",
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualStartTime",
            "ActualEndTime",//10
            "ScheduledDate",
            "ActualDuration",
            "SerialNum",
            "cusCode",
            "cusName",//15
            "ArcusName",//16
            "ArJobStatus"//17
    };

    public static final String GetServiceJobInvoicePHP = "Service/GetServiceJobInvoice";
    public static final String GetServiceJobInvoiceTag = "GetServiceJobInvoice";
    public static final String[] GetServiceJobInvoiceKeys = new String[]{
            "JobID"
    };
    public static final String[] GetServiceJobInvoiceJson = new String[]{
            "VAT",
            "GrandTotal",
            "SubTotal",
            "PayType",
            "PayMode",
            "ItemData",
            "Discount",
            "FSCData",
            "fscTotal"
    };

    public static final String[] GetServiceJobInvoiceItemsJson = new String[]{
            "prdCode",
            "prdName",
            "prdID",
            "categoryID",
            "BrandID",
            "IsChargable",
            "UOM",
            "Qty",
            "Price",
            "LineTotal",
            "Discount"
    };
    public static final String[] GetServiceChargeJson = new String[]{
            "sal_ID",
            "fsc_Name",
            "fsc_Price"
    };


    public static final String SelectTargetSummaryMTDHeaderPHP = "Target/SelectTargetSummaryMTDHeader";
    public static final String SelectTargetSummaryMTDTag = "SelectTargetSummaryMTDHeader";
    public static final String[] SelectTargetSummaryMTDHeaderKeys = new String[]{
            "Route"
    };
    public static final String[] SelectTargetSummaryMTDHeaderJSON = new String[]{
            "month",
            "TotwrkDays",
            "CmpltdwrkDays"
    };


    public static final String SelectTargetSummaryMTDDetailsPHP = "Target/SelectTargetSummaryMTDDetails";
    public static final String SelectTargetSummaryMTDDetailsTag = "SelectTargetSummaryMTDDetails";
    public static final String[] SelectTargetSummaryMTDDetailsKeys = new String[]{
            "fromdate",
            "Route"
    };
    public static final String[] SelectTargetSummaryMTDDetailsJSON = new String[]{
            "targetAmnt",
            "AchvdAmnt",
            "MTDGapAmnt",
            "MonthlyGapAmnt",
            "AchvdQty",
            "MTDGapQty",
            "MonthlyGapQty",
            "targetQty",
            "AchvdAmntPer",
            "MonthlyGapAmntper",
            "AchvdQtyper",
            "MonthlyGapQtyper",
            "MTDGapAmntper",
            "MTDGapQtyper"
    };


    public static final String SelectTargetPackageSummaryMTDDetailsPHP = "Target/SelectTargetPackageSummaryMTDDetails";
    public static final String SelectTargetPackageSummaryMTDDetailsTag = "SelectTargetPackageSummaryMTDDetails";
    public static final String[] SelectTargetPackageSummaryMTDDetailsKeys = new String[]{
            "fromdate",
            "Route"
    };
    public static final String[] SelectTargetPackageSummaryMTDDetailsJSON = new String[]{
            "packageNo",
            "package",
            "MTDGapAmnt",
            "MonthlyGapAmnt",
            "AchvdQty",
            "AchvdQtyper",
            "MTDGapQty",
            "MonthlyGapQty",
            "MonthlyGapQtyper",
            "targetQty",
            "targetAmnt",
            "AchvdAmnt",
            "AchvdAmntper",
            "MonthlygapAmnt",
            "MonthlygapAmntper",
            "ItemCount",
            "pkgId",
            "MTDGapAmntper",
            "MTDGapQtyper"
    };

    ///Order status List Php Constants
    public static final String OrderHeaderListPHP = "Order/GetOrderHeader";
    public static final String OrderHeaderListTag = "GetOrderHeader";
    public static final String[] OrderHeaderListRequestKeys = new String[]{
            "rotID",
            "FromDate",
            "ToDate"
    };
    public static final String[] OrderHeaderListJson = new String[]{
            "ord_ID",
            "OrderID",
            "date",
            "Time",
            "cus_ID",
            "rot_ID",
            "Status",
            "SubTotal",
            "VAT",
            "GrandTotal",
            "ExpectedDelDate",
            "PayMode",
            "Discount",
            "SubTotalWODiscount",
            "cus_Code",
            "cus_Name",
            "ord_AssignedRot"
    };

    ///Order detail List Php Constants
    public static final String OrderDetailListPHP = "Order/GetOrderDetail";
    public static final String OrderDetailListTag = "GetOrderHeader";
    public static final String[] OrderDetailListRequestKeys = new String[]{
            "ordID"
    };
    public static final String[] OrderDetailListJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",//5
            "prd_code",
            "HigherPrice",
            "LowerPrice",
            "Price",
            "TotalQty",//10
            "SubTotal",
            "VatPercent",
            "VatAmount",
            "Discount",
            "GrandTotal",//15
            "TransType",
            "StdHighPrice",
            "StdLowPrice",
            "SellingHighPrice",
            "SellingLowPrice",//20
            "HigherUPC",
            "LowerUPC",
            "prd_ArName"
    };

    //CusMapHeader Php Constants
    public static final String TransInRotProductsPHP = "p_offline_SelTransInRotProducts.php";
    public static final String TransInRotProductsTag = "SelTransInRotProducts";
    public static final String[] TransInRotProductsRequestKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] TransInRotProductsJson = new String[]{
            "prd_ID"
    };
    public static final String OrderLPOImagePHP = "Order/PostOrderLPO";
    public static final String OrderLPORequestImageTag = "OrderLPOImage";
    public static final String[] OrderLPORequestImageRequestKeys = new String[]{
            "OrderNo",
            "UserID",
            "attachType"

    };

    public static final String[] OrderLPORequestImageJson = new String[]{
            "Mode",
            "Status"
    };
    public static final String CusTransAttachmentImagePHP = "Order/PostCusTransAttachment";
    public static final String CusTransAttachmentRequestImageTag = "TransAttachment";
    public static final String[] CusTransAttachmentRequestImageRequestKeys = new String[]{
            "TransNo",
            "CusOperation",
            "attachType"

    };

    public static final String[] CusTransAttachmentRequestImageJson = new String[]{
            "Mode",
            "Status"
    };
    //Dispute Request Header Data
    public static final String GetDisputeRequestHeaderPHP = "ActionHistory/GetDisputeReqHeaderData";
    public static final String GetDisputeRequestHeaderTag = "GetDisputeRequestHeader";
    public static final String[] GetDisputeRequestHeaderKeys = new String[]{
            "udp_ID",
            "cus_ID ",
            "cse_ID"
    };
    public static final String[] GetDisputeRequestHeaderJson = new String[]{

            "RequestID",
            "RequestNumber",
            "rot_ID",
            "cus_ID",
            "OtherInfo",
            "Remark",
            "Image",
            "Amount",
            "Type",
            "CreatedDate",
            "Status"
    };

    //Dispute Request Detail Data
    public static final String GetDisputeRequestDetailDataPHP = "ActionHistory/GetDisputeReqDetailData";
    public static final String GetDisputeRequestDetailDataTag = "GetDisputeRequestDetailData";
    public static final String[] GetDisputeRequestDetailDataKeys = new String[]{
            "RequestID"

    };
    public static final String[] GetDisputeRequestDetailDataJson = new String[]{
            "RequestID",
            "oid_ID ",
            "balance",
            "InvoicedDate",
            "InvoiceID ",
            "InvoiceAmount"
    };

    //GetOutstandingInvoices
    public static final String OutstandingInvoicePHP = "DisputeNoteReq/GetOutstandingInvoices";
    public static final String OutstandingInvoiceTag = "OutstandingInvoices";
    public static final String[] OutstandingInvoiceKeys = new String[]{
            "cus_ID",
            "UserId"


    };
    public static final String[] OutstandingInvoiceJson = new String[]{

            "oid_ID",
            "cus_ID",
            "inv_ID",
            "InvoiceNumber",
            "InvoicedDate",
            "InvoiceAmount",
            "InvoiceBalance"
    };

    //    PostDisputeNoteRequest
    public static final String PostDisputeNoteRequestPHP = "DisputeNoteReq/PostDisputeNoteRequest";
    public static final String PostDisputeNoteRequestTag = "PostDisputeNote";
    public static final String[] PostDisputeNoteRequestKeys = new String[]{
            "rotID",
            "cusID",
            "udpID",
            "type",
            "date",
            "Remark",
            "JSONString",
            "OtherInfo",
            "Amount",
            "usrID",
            "cseID",
            "CompanyCode"


    };

    public static final String[] PostDisputeNoteRequestJson = new String[]{

            "Res",
            "Message",
            "TransID"
    };
    //    PosDisputeImage
    public static final String PosDisputeImagePHP = "DisputeNoteReq/PosDisputeImage";
    public static final String PosDisputeImageTag = "DisputeImage";
    public static final String[] PosDisputeImageKeys = new String[]{

            "TransID"


    };

    public static final String[] PosDisputeImageJson = new String[]{

            "Res",
            "Message"

    };


    //    GetDisputeReqHeaderData
    public static final String DisputeReqHeaderDataPHP = "DisputeNoteReq/GetDisputeReqHeaderData";
    public static final String DisputeReqHeaderDataTag = "DisputeReqHeaderData";
    public static final String[] DisputeReqHeaderDataRequestKeys = new String[]{
            "rot_ID",
            "UserId"


    };

    public static final String[] DisputeReqHeaderDataJson = new String[]{

            "RequestID",
            "RequestNumber",
            "rot_ID",
            "cus_ID",
            "OtherInfo",
            "Remark",
            "Image",
            "Amount",
            "Type",
            "CreatedDate",
            "Status"
    };
    //    GetDisputeReqDetailData
    public static final String DisputeReqDetailDataPHP = "DisputeNoteReq/GetDisputeReqDetailData";
    public static final String DisputeReqDetailDataTag = "DisputeReqDetailData";
    public static final String[] DisputeReqDetailDataRequestKeys = new String[]{
            "RequestID"


    };

    public static final String[] DisputeReqDetailDataJson = new String[]{

            "RequestID",
            "oid_ID",
            "balance",
            "InvoicedDate",
            "InvoiceID",
            "InvoiceAmount"
    };
    //    GetCompletedDisputeReqHeaderData
    public static final String CompletedDisputeReqHeaderDataPHP = "DisputeNoteReq/GetCompletedDisputeReqHeaderData";
    public static final String CompletedDisputeReqHeaderDataTag = "CompletedDisputeReqHeaderData";
    public static final String[] CompletedDisputeReqHeaderDataRequestKeys = new String[]{
            "rot_ID",
            "UserId"


    };

    public static final String[] CompletedDisputeReqHeaderDataJson = new String[]{

            "RequestID",
            "RequestNumber",
            "rot_ID",
            "cus_ID",
            "OtherInfo",
            "Remark",
            "Image",
            "Amount",
            "Type",
            "CreatedDate",
            "ResponseRemark",
            "Status"
    };

    //GetCompletedDisputeReqDetailData
    public static final String CompletedDisputeReqDetailDataPHP = "DisputeNoteReq/GetCompletedDisputeReqDetailData";
    public static final String CompletedDisputeReqDetailDataTag = "CompletedDisputeReqDetailData";
    public static final String[] CompletedDisputeReqDetailDataRequestKeys = new String[]{
            "RequestID"


    };

    public static final String[] CompletedDisputeReqDetailDataJson = new String[]{

            "RequestID",
            "oid_ID",
            "balance",
            "InvoicedDate",
            "InvoiceID",
            "InvoiceAmount"
    };


    public static final String GetScheduleRtnDataPHP = "Return/GetScheduleRtnHeaderData";
    public static final String GetScheduleRtnDataTag = "GetScheduleRtnData";
    public static final String[] GetScheduleRtnDataKeys = new String[]{
            "rot_ID",
            "UserId"
    };
    public static final String[] GetScheduleRtnDataJson = new String[]{
            "RequestID",
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType",
            "SubTotal",
            "Vat",
            "Total",
            "Status",
            "cus_Code",
            "cus_Name",
            "Signature",
            "Attachment",
            "Remark",
            "Time",
            "cus_ArName",
            "InvoiceType",
            "ReturnBatchSetting"//20

    };

    public static final String PostScheduleRtnImagePHP = "Return/PostScheduleRtnImage";
    public static final String PostScheduleRtnImageTag = "PostScheduleRtnImage";
    public static final String[] PostScheduleRtnImageKeys = new String[]{
            "prdID",
            "TransID"
    };
    public static final String[] PostScheduleRtnImageJson = new String[]{
            "Res",
            "Message"
    };


    public static final String PostScheduledReturnRequestPHP = "Return/PostScheduledReturnRequest";
    public static final String PostScheduledReturnRequestTag = "PostScheduledReturnRequest";
    public static final String[] PostScheduledReturnRequestKeys = new String[]{
            "rotID",
            "cseID",
            "cusID",
            "udpID",
            "type",
            "date",
            "Remark",
            "JSONString",
            "InvoiceID",
            "usrID",
            "SubTotal",
            "Vat",
            "Total",
            "Signature",
            "RetReqSeq",
            "BatchJSONString",
            "CompanyCode",
            "ReturnBatchSetting",
            "XMLApprovalID"

    };
    public static final String[] PostScheduledReturnRequestJson = new String[]{
            "Res",
            "Message",
            "TransID"
    };


    public static final String GetScheduleRtnInvoiceHeaderDataPHP = "Return/GetScheduleRtnInvoiceHeaderData";
    public static final String GetScheduleRtnInvoiceHeaderDataTag = "GetScheduleRtnInvoiceHeaderData";
    public static final String[] GetScheduleRtnInvoiceHeaderDataKeys = new String[]{
            "rot_ID",
            "UserId"

    };
    public static final String[] GetScheduleRtnInvoiceHeaderDataJson = new String[]{
            "InvoiceNumber",
            "date",
            "rot_ID",
            "cus_ID",
            "inv_ID"
    };

    public static final String GetScheduleRtnDetailDataPHP = "Return/GetScheduleRtnInvoiceDetailData";
    public static final String GetScheduleRtnDetailDataTag = "GetScheduleRtnInvoiceDetailData";
    public static final String[] GetScheduleRtnDetailDataKeys = new String[]{
            "inv_ID"

    };
    public static final String[] GetScheduleRtnDetailDataJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",  //5
            "prd_code",
            "prd_LongDesc",
            "prd_cat_id",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",  //11
            "prd_LongDescArabic",
            "prd_Image",
            "HigherPrice",
            "LowerPrice",
            "VatPerc",
            "prd_IsBatchItem",  //17
            "BatchSerial",
            "ind_TransType"

    };
    public static final String[] GetScheduleRtnDetailBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "ind_itm_ID",
            "inv_ID"
    };
    //credit note request - get customer invoice number
    public static final String GetCustomerInvoicePHP = "CreditNote/GetCustomerInvoice";
    public static final String GetCustomerInvoiceTag = "GetCustomerInvoice";
    public static final String[] GetCustomerInvoiceRequestKeys = new String[]{
            "cusid",
            "prdID"
    };
    public static final String[] GetCustomerInvoiceJson = new String[]{
            "InvID",
            "InvNo"
    };

    //credit note request - get invoice wise items
    public static final String GetInvoicewiseItemsPHP = "CreditNote/GetInvoicewiseItems";
    public static final String GetInvoicewiseItemsTag = "GetInvoicewiseItems";
    public static final String[] GetInvoicewiseItemsRequestKeys = new String[]{
            "cusid"
    };
    public static final String[] GetInvoicewiseItemsJson = new String[]{
            "prdid",
            "prd_Code",
            "prd_Name",
            "prd_ArName",
            "Weighingitem"
    };

    //credit note request - get  items details
    public static final String GetInvItemsDataPHP = "CreditNote/GetInvItemsData";
    public static final String GetInvItemsDataTag = "GetInvItemsData";
    public static final String[] GetInvItemsDataRequestKeys = new String[]{
            "InvItmid",
            "InvId"
    };
    public static final String[] GetInvItemsDataJson = new String[]{
            "HigherUOM",
            "HigherQty",
            "LowerUOM",
            "LowerQty",
            "GrandTotal"
    };
    //credit note request - proceed image
    public static final String InsCreditNoteReqPHP = "CreditNote/InsCreditNoteReq";
    public static final String InsCreditNoteReqTag = "InsCreditNoteReq";
    public static final String[] InsCreditNoteReqKeys = new String[]{
            "rotid",
            "cusid",
            "subtotal",
            "Amount",
            "usrid",
            "Detaildata",
            "cseID",
            "udpID",
            "CompanyCode"

    };
    public static final String[] InsCreditNoteReqJson = new String[]{
            "Mode",
            "Status",
            "ReqID"
    };
    //credit note request - fragment page
    public static final String PostCreditNoteReqImagePHP = "CreditNote/PostCreditNoteReqImage";
    public static final String PostCreditNoteReqImageTag = "PostCreditNoteReqImage";
    public static final String[] PostCreditNoteReqImageRequestKeys = new String[]{
            "prdID",
            "ReqID"
    };
    public static final String[] PostCreditNoteReqImageJson = new String[]{
            "Res",
            "Message"
    };

    //credit note header kpi
    public static final String SelCreditNoteHeaderPHP = "ActionHistory/SelCreditNoteHeader";
    public static final String SelCreditNoteHeaderTag = "SelCreditNoteHeader";
    public static final String[] SelCreditNoteHeaderKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] SelCreditNoteHeaderJson = new String[]{
            "Reqno",
            "Amount",
            "vat",
            "subtotal",
            "Date",
            "Time",
            "Status",
            "reqID"
    };
    //credit note detail kpi
    public static final String GetCreditNoteDetailPHP = "ActionHistory/GetCNRDetail";
    public static final String GetCreditNoteDetailTag = "GetCreditNRDetail";
    public static final String[] GetCreditNoteDetailKeys = new String[]{
            "reqID"
    };
    public static final String[] GetCreditNRDetailJson = new String[]{
            "invid",
            "itmid",
            "prdcode",
            "prdname",
            "huom",
            "hqty",
            "luom",
            "lqty",
            "amount",
            "rsnid",
            "cnrimage",
            "invno",
            "prdArname"
    };

    //credit note request - open credit note req
    public static final String GetOpenCNRPHP = "CreditNote/GetOpenCNR";
    public static final String GetOpenCNRTag = "GetOpenCNR";
    public static final String[] GetOpenCNRrequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetOpenCNRJson = new String[]{
            "Reqno",
            "Amount",
            "Date",
            "Time",
            "reqID",
            "vat",
            "subtotal"

    };
    //credit note request - completed credit note req
    public static final String GetPreviousCNRPHP = "CreditNote/GetPreviousCNR";
    public static final String GetPreviousCNRTag = "GetPreviousCNR";
    public static final String[] GetPreviousCNRRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetPreviousCNRJson = new String[]{
            "Reqno",
            "Amount",
            "vat",
            "subtotal",
            "Date",
            "Time",
            "Status",
            "reqID"
    };
    //credit note request - completed credit note req detail page
    public static final String GetCNRDetailPHP = "CreditNote/GetCNRDetail";
    public static final String GetCNRDetailTag = "GetCNRDetail";
    public static final String[] GetCNRDetailRequestKeys = new String[]{
            "reqID",
    };
    public static final String[] GetCNRDetailJson = new String[]{
            "invid",
            "itmid",
            "prdcode",
            "prdname",
            "huom",
            "hqty",
            "luom",
            "lqty",
            "amount",
            "rsnid",
            "cnrimage",
            "invno",
            "Arprdname"
    };

    //Part
    public static final String PartialDeliveryApprovalPHP = "Delivery/PostPartialDelivery";
    public static final String PartialDeliveryApprovalTag = "PartialDeliveryAppr";
    public static final String[] PartialDeliveryApprovalRequestKeys = new String[]{
            "OrderId",
            "Status",
            "UserId",
            "FinalAmount",
            "JSONString",
            "JsonBatch", //{"PrdID":"1", "BatchNum":"111", "BatchExpiry":"20241024", "BatchQty":"10"}
            "CompanyCode"
    };
    public static final String[] PartialDeliveryApprovalJson = new String[]{
            "Mode",
            "Status"
    };

    public static final String PostPriceUpdatePHP = "PriceUpdate/PostPriceUpdate";
    public static final String PostPriceUpdateTag = "PostPriceUpdate";
    public static final String[] PostPriceUpdateDataKeys = new String[]{
            "rotID",
            "cusID",
            "udpID",
            "usrID",
            "ReqID",
            "JSONString",
            "OrderNo",
            "TotalCreditlimit",
            "CompanyCode",
            "cseID"

    };
    public static final String[] PostPriceUpdateJson = new String[]{
            "Mode",
            "Status",
            "TransId"
    };

    public static final String InsAHVoidPHP = "Void/InsVoidTransaction";
    public static final String InsAHVoidTag = "InsAHVoid";
    public static final String[] InsAHVoidDataKeys = new String[]{
            "TrnNumber",
            "UdpID",
            "Type",
            "UserID",
            "CusID",
            "CompanyCode"

    };
    public static final String[] InsAHVoidJson = new String[]{
            "Res",
            "Title",
            "TransID"
    };

    public static final String InsBankDetailsPHP = "AR/ARorAdvUpdate";
    public static final String InsBankDetailsTag = "ARorAdvUpdate";
    public static final String[] InsBankDetailsDataKeys = new String[]{
            "Type",
            "ID",
            "Date",
            "BankID",
            "ChequeNo",
            "UsrID"


    };
    public static final String[] InsBankDetailsJson = new String[]{
            "Res",
            "Mode",
            "Desc"
    };


    public static final String GetVoidStatusPHP = "Void/VoidStatus";
    public static final String GetVoidStatusTag = "PostVoidStatus";
    public static final String[] GetVoidStatusDataKeys = new String[]{
            "TrnNumber"

    };
    public static final String[] GetVoidStatusJson = new String[]{
            "Status",
    };


    public static final String InsJourneyPlanSeqRequestPHP = "Master/InsJourneyPlanSeqRequest";
    public static final String InsJourneyPlanSeqRequestTag = "InsJourneyPlanSeqRequest";
    public static final String[] InsJourneyPlanSeqRequestDataKeys = new String[]{
            "UserID",
            "rotId",
            "cusID",
            "udpId",
            "PrevSeq",
            "CurrentSeq",
            "rsnID",
            "CompanyCode"

    };
    public static final String[] InsJourneyPlanSeqRequestJson = new String[]{
            "res",
            "des"
    };


    public static final String GetJPApprovalStatusPHP = "Master/GetJPApprovalStatus";
    public static final String GetJPApprovalStatusTag = "GetJPApprovalStatus";
    public static final String[] GetJPApprovalStatusDataKeys = new String[]{
            "ApprovalID"

    };
    public static final String[] GetJPApprovalStatusJson = new String[]{
            "Status"
    };

    public static final String GetJPApprovalCancelPHP = "Master/GetJPApprovalCancel";
    public static final String GetJPApprovalCancelTag = "GetJPApprovalCancel";
    public static final String[] GetJPApprovalCancelDataKeys = new String[]{
            "ApprovalID"

    };
    public static final String[] GetJPApprovalCancelJson = new String[]{
            "Res",
            "Message"
    };


    public static final String GetPDApprovalStatusPHP = "Delivery/GetDeliveryApprovalHeaderStatus";
    public static final String GetPDApprovalStatusTag = "GetPDApprovalStatus";
    public static final String[] GetPDApprovalStatusDataKeys = new String[]{
            "OrderId",
            "UserId"


    };
    public static final String[] GetPDApprovalStatusJson = new String[]{
            "ApprovalStatus"
    };


    public static final String GetPDProductApprovalStatusPHP = "Delivery/GetProductwisePDApprovalStatus";
    public static final String GetPDProductApprovalStatusTag = "GetPDProductApprovalStatus";
    public static final String[] GetPDProductApprovalStatusDataKeys = new String[]{
            "OrderId"

    };
    public static final String[] GetPDProductApprovalStatusJson = new String[]{
            "prdid",
            "ApprovalStatus",
            "HeaderId"
    };


    public static final String GetApprovalStatusPHP = "PriceUpdate/GetPriceUpdateApprovalHeaderStatus";
    public static final String GetApprovalStatusTag = "GetApprovalStatus";
    public static final String[] GetApprovalStatusDataKeys = new String[]{
            "rotID",
            "cusID"

    };
    public static final String[] GetApprovalStatusJson = new String[]{
            "ApprovalStatus"
    };


    public static final String GetProductApprovalStatusPHP = "PriceUpdate/GetProductwiseApprovalStatus";
    public static final String GetProductApprovalStatusTag = "GetProductApprovalStatus";
    public static final String[] GetProductApprovalStatusDataKeys = new String[]{
            "rotID",
            "cusID",
            "ReqID"

    };
    public static final String[] GetProductApprovalStatusJson = new String[]{
            "prdid",
            "ApprovalStatus",
            "ApprovedLowerPrice",
            "ApprovedHigherPrice",
            "HigherUOM",
            "LowerUOM",
            "HeaderID"
    };

    //    GetDisputeReqHeaderData
    public static final String PreviousVariancesPHP = "Master/GetPreviousVariances";
    public static final String PreviousVariancesTag = "PreviousVariances";
    public static final String[] PreviousVariancesRequestKeys = new String[]{
            "udp_ID"
    };

    public static final String[] PreviousVariancesJson = new String[]{
            "Variance",
            "Date"
    };

    public static final String GetScheduleRtnDetailDatasPHP = "Return/GetScheduleRtnDetailData";
    public static final String GetScheduleRtnDetailDatasTag = "GetScheduleRtnDetailData";
    public static final String[] GetScheduleRtnDetailDatasKeys = new String[]{
            "RequestID"
    };
    public static final String[] GetScheduleRtnDetailDatasJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",
            "prd_code",//6
            "prd_LongDesc",
            "prd_cat_id",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "prd_LongDescArabic",
            "prd_Image",
            "InvoiceNumber",
            "inv_ID",
            "Image",
            "Reason",
            "Status",
            "Vat",
            "GrandTotal",//20
            "HigherPrice",
            "LowerPrice",
            "Spec",
            "BatchSerial",//24
            "TransType"//25
    };
    public static final String[] GetScheduleRtnDetailDatasBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "Quantity",
            "InvID",
            "ProductID"
    };
    //    KPIService/GetServiceJobsCount
    public static final String GetServiceJobsCountPHP = "KPIService/GetServiceJobsCount";
    public static final String GetServiceJobsCountTag = "GetServiceJobsCount";
    public static final String[] GetServiceJobsCountRequestKeys = new String[]{
            "rotID"
    };

    public static final String[] GetServiceJobsCountJson = new String[]{

            "totalPlanned",
            "completed",
            "Pending"
    };
    //   KPIService/GetAttendedServiceJobsCount
    public static final String GetAttendedServiceJobsCountPHP = "KPIService/GetAttendedServiceJobsCount";
    public static final String GetAttendedServiceJobsCountTag = "GetAttendedServiceJobsCount";
    public static final String[] GetAttendedServiceJobsCountRequestKeys = new String[]{
            "rotID"
    };

    public static final String[] GetAttendedServiceJobsCountJson = new String[]{

            "Actual",
            "Planned",
            "UnPlanned",
            "Total"
    };
    //   KPIService/GetInvoiceAmountServiceJobs
    public static final String GetInvoiceAmountServiceJobsPHP = "KPIService/GetInvoiceAmountServiceJobs";
    public static final String GetInvoiceAmountServiceJobsTag = "GetInvoiceAmount";
    public static final String[] GetInvoiceAmountServiceJobsRequestKeys = new String[]{
            "rotID"
    };

    public static final String[] GetInvoiceAmountServiceJobsJson = new String[]{

            "InvoicedAmount",
            "Credit",
            "OnlinePayment",
            "POS",
            "HardCash"
    };
    //   KPIService/GetInvoiceCountsServiceJobs
    public static final String GetInvoiceCountsServiceJobsPHP = "KPIService/GetInvoiceCountsServiceJobs";
    public static final String GetInvoiceCountsServiceJobsTag = "GetInvoiceCounts";
    public static final String[] GetInvoiceCountsServiceJobsRequestKeys = new String[]{
            "rotID"
    };

    public static final String[] GetInvoiceCountsServiceJobsJson = new String[]{

            "CRcount",
            "CScount",
            "OPcount",
            "POScount"
    };
    //   KPIService/GetAllAssetsCounts
    public static final String GetAllAssetsCountsPHP = "KPIService/GetAllAssetsCounts";
    public static final String GetAllAssetsCountsTag = "GetAllAssetsCounts";
    public static final String[] GetAllAssetsCountsRequestKeys = new String[]{
            "rotID"
    };

    public static final String[] GetAllAssetsCountsJson = new String[]{

            "TotalVisited",
            "Tracked",
            "NotTracked"
    };

    //   KPIService/GetAllAssetsCounts
    public static final String GetAssetsAddRemoveReqCountsPHP = "KPIService/GetAssetsAddRemoveReqCounts";
    public static final String GetAssetsAddRemoveReqCountsTag = "GetAssetsAddRemoveReqCounts";
    public static final String[] GetAssetsAddRemoveReqCountsKeys = new String[]{
            "rotID"
    };

    public static final String[] GetAssetsAddRemoveReqCountsJson = new String[]{

            "AddreqCount",
            "RemReqCount",
            "TotalServiceRequest",
            "OpenServiceRequest",
            "ResolvedServiceRequest"
    };

    //   GetServiceJobs
    public static final String ServiceJobsPHP = "KPIService/GetServiceJobs";
    public static final String ServiceJobsTag = "ServiceJobs";
    public static final String[] ServiceJobsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] ServiceJobsJson = new String[]{

            "ReqID",
            "RequestID",
            "AssetID",
            "AssetName",
            "AssetCode",
            "SerialNo",
            "ComplaintTypeID",
            "ComplaintType",
            "Remarks",
            "cus_ID",
            "Images",
            "jobID",
            "jobNumber",
            "ScheduledDate",
            "Status",
            "CreatedDate", "ComplaintTitle",
            "cuscode",
            "cusname",
            "JobStatus",
            "Duration",
            "ActualDuration",
            "ExpectedStartTime",
            "ActualStartTime"

//            "ReqID",//0
//            "AssetID",
//            "AssetName",
//            "AssetCode",
//            "cus_ID",
//            "ComplaintType",//5
//            "ComplaintTypeID",
//            "RequestID",
//            "Status",
//            "CreatedDate",
//            "Images",//10
//            "Remarks",
//            "ComplaintTitle",
//            "jobID",
//            "jobNumber",
//            "SerialNo",//15
//            "ScheduledDate",
//            "cuscode",
//            "cusname",
//            "JobStatus"

    };
    //   GetPlannedServiceJobs
    public static final String PlannedServiceJobsPHP = "KPIService/GetPlannedServiceJobs";
    public static final String PlannedServiceJobsTag = "PlannedServiceJobs";
    public static final String[] PlannedServiceJobsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] PlannedServiceJobsJson = new String[]{
            "AssetID",
            "AssetRefName",
            "SerialNo",
            "Complaint",
            "Remarks",
            "cus_ID",
            "Images",
            "Status",
            "CreatedDate",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "CreatedTime",
            "AssetTypeID",
            "ComplaintID",
            "AssetTypeCode",
            "RequestID",
            "ComplaintType",
            "cuscode",
            "cusname",
            "Type",
            "JobID",
            "JobNumber",
            "ScheduledDate",
            "Duration",
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualStartTime",
            "ActualEndTime",
            "ActualDuration"

    };
    //   GetActualServiceJobs
    public static final String ActualServiceJobsPHP = "KPIService/GetActualServiceJobs";
    public static final String ActualServiceJobsTag = "PlannedServiceJobs";
    public static final String[] ActualServiceJobsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] ActualServiceJobsJson = new String[]{
            "AssetID",
            "AssetRefName",
            "SerialNo",
            "Complaint",
            "Remarks",
            "cus_ID",
            "Images",
            "Status",
            "CreatedDate",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "CreatedTime",
            "AssetTypeID",
            "ComplaintID",
            "AssetTypeCode",
            "RequestID",
            "ComplaintType",
            "cuscode",
            "cusname",
            "Type",
            "JobID",
            "JobNumber",
            "ScheduledDate",
            "Duration",
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualStartTime",
            "ActualEndTime",
            "ActualDuration"

    };

    //   GetServiceRequests
    public static final String ServiceRequestsPHP = "KPIService/GetServiceRequests";
    public static final String ServiceRequestsTag = "ServiceRequests";
    public static final String[] ServiceRequestsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] ServiceRequestsJson = new String[]{

            "AssetID",
            "AssetRefName",
            "SerialNo",
            "cus_ID",
            "AssetMandColumns",
            "Status",
            "CreatedDate",
            "Images",
            "Remarks",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "TroubleShoots",
            "AssignedRotID",
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "AssetTypeID",
            "CreatedTime",
            "ComplaintID",
            "AssetTypeCode",
            "Complaint",
            "RequestID",
            "SerialNum",
            "ComplaintType",
            "cuscode",
            "cusname"

    };

    public static final String GetAssetAddRequestAHPHP = "ActionHistory/SelectAssetAddRequest";
    public static final String GetAssetAddRequestAHTag = "AssetAddRequest";
    public static final String[] GetAssetAddRequestAHKeys = new String[]{
            "udp_ID",
            "cus_ID"


    };
    public static final String[] GetAssetAddRequestAHJson = new String[]{
            "AssetAddReqID",//0
            "aah_slno",
            "aah_Name",//2
            "aah_rsn_ID",
            "aah_Remarks",//4
            "aah_img",
            "udp_ID",
            "cus_ID",
            "cus_Code",
            "cus_Name",//9
            "rot_ID",
            "rot_Code",
            "rot_Name",//12
            "ast_ID",
            "ast_Code",
            "ast_Name",//15
            "CreatedDate",
            "rsn_ID",
            "rsn_Name",//18
            "Status",
            "aah_ArName",//20
            "aah_ArRemarks",//21
            "cus_ArName",//22
            "rot_ArName",//23
            "ast_ArName",//24
            "rsn_ArName"//25
    };

    public static final String GetAssetRemoveRequestAHPHP = "ActionHistory/SelectAssetRemoveRequest";
    public static final String GetAssetRemoveRequestAHTag = "AssetRemoveRequest";
    public static final String[] GetAssetRemoveRequestAHKeys = new String[]{
            "udp_ID",
            "cus_ID"
    };
    public static final String[] GetAssetRemoveRequestAHJson = new String[]{
            "AssetRemoveReqID",//0
            "arq_asc_ID",
            "arq_Remarks",
            "arq_img",
            "atm_Code",
            "atm_Name",//5
            "cus_ID",
            "cus_Code",
            "cus_Name",//8
            "rot_ID",
            "rot_Code",
            "rot_Name",//11
            "ast_ID",
            "ast_Code",
            "ast_Name",//14
            "CreatedDate",
            "rsn_ID",
            "rsn_Name",//17
            "rsn_Type",
            "Status",
            "atm_ArName",//20
            "cus_ArName",//21
            "rot_ArName",//22
            "ast_ArName",//23
            "rsn_ArName"//24
    };
    public static final String GetServiceRequestHeaderAHPHP = "ActionHistory/SelectServiceRequestHeader";
    public static final String GetServiceRequestHeaderAHTag = "ServiceRequestHeader";
    public static final String[] GetServiceRequestHeaderAHKeys = new String[]{
            "udp_ID",
            "cus_ID"
    };
    public static final String[] GetServiceRequestHeaderAHJson = new String[]{
            "ServiceReqID",
            "snr_Code",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "atm_ID",
            "atm_Code",
            "atm_Name",
            "CreatedDate",
            "Status",
            "ast_ArName",//10
            "atm_ArName"//11
    };
    //Action history-field service -service request detail
    public static final String GetAHSelectServiceRequestDetailPHP = "ActionHistory/SelectServiceRequestDetail";
    public static final String GetAHSelectServiceRequestDetailTag = "AHSelectServiceRequestDetail";
    public static final String[] GetAHSelectServiceRequestDetailRequestKeys = new String[]{
            "ServiceReqID"
    };
    public static final String[] GetAHSelectServiceRequestDetailJson = new String[]{
            "ServiceReqID",
            "snr_Code",
            "snr_Complaint",
            "snr_Remarks",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "atm_ID",
            "atm_Code",
            "atm_Name",
            "cst_Name",
            "TroubleShoots",
            "snr_Image",
            "ModifiedDate",
            "CreatedDate",
            "Status",
            "ast_ArName",//16
            "atm_ArName",//17
            "cst_ArName",//18
            "snr_ArRemarks",
            "snr_ArComplaint"
    };

    public static final String GetServiceJobHeaderAHPHP = "ActionHistory/SelectServiceJobHeader";
    public static final String GetServiceJobHeaderAHTag = "ServiceJobHeader";
    public static final String[] GetServiceJobHeaderAHKeys = new String[]{
            "udp_ID",
            "cus_ID"
    };
    public static final String[] GetServiceJobHeaderAHJson = new String[]{
            "ServiceJobID",
            "sjh_Number",
            "ServiceReqID",
            "snr_Code",
            "ast_ID",
            "ast_Code",
            "ast_Name",//6
            "atm_ID",
            "atm_Code",
            "atm_Name",//9
            "CreatedDate",
            "Status",
            "CusName",//12
            "CusCode",
            "ComplaintTitle",//14
            "ComplaintType",//15
            "ComplaintTypeID",
            "ReqComments",
            "ReqImages",
            "ast_ArName",//19
            "atm_ArName",//20
            "ArCusName",//21
            "ArComplaintTitle",//22
            "ArComplaintType"//23
    };


//    public static final String GetReturnApprovalStatusPHP = "Return/GetReturnApprovalHeaderStatus";
//    public static final String GetReturnApprovalStatusTag = "GetReturnApprovalStatus";
//    public static final String[] GetReturnApprovalStatusKeys = new String[]{
//            "ReturnID",
//            "UserId"
//    };
//    public static final String[] GetReturnApprovalStatusJson = new String[]{
//            "ApprovalStatus"
//    };
//
//    public static final String GetReturnApprovalItemStatusPHP = "Return/GetRetrunApprovalStatus";
//    public static final String GetReturnApprovalItemStatusTag = "GetReturnApprovalItemStatus";
//    public static final String[] GetReturnApprovalItemStatusKeys = new String[]{
//            "ReturnID",
//            "UserId"
//    };
//    public static final String[] GetReturnApprovalItemStatusJson = new String[]{
//            "ApprovalStatus",
//            "Products",
//            "ReasonID"
//    };

    ///Order status List Php Constants
    public static final String ImageCaptureListPHP = "AppService/GetImageCapture";
    public static final String ImageCaptureListTag = "ImageCapture";
    public static final String[] ImageCaptureListRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] ImageCaptureListJson = new String[]{
            "meiID",
            "Date",
            "Type",
            "Images",
            "Remarks"
    };


    public static final String ServiceFieldsPHP = "KPIService/GetServiceFields";
    public static final String ServiceFieldsTag = "ServiceFields";
    public static final String[] ServiceFieldsKeys = new String[]{
            "ServiceReqID"
    };
    public static final String[] ServiceFieldsJson = new String[]{
//            "Asset",
//            "Date",
//            "Complaint",
//            "ServiceReqRemarks",
//            "ServiceReqImages",
//            "TroubleShoots",
//            "Status",
//            "JobHeader",// {JobID,JobNumber,Asset,Date,JobStatus},
//            "RespondedDate",
//            "SerialNum",
//            "ComplaintType"

            "Asset",
            "Date",
            "Complaint",
            "ServiceReqRemarks",
            "ServiceReqImages",
            "TroubleShoots",
            "RespondedDate",
            "Status",
            "SerialNum",
            "ComplaintType",
            "JobHeader"
    };
    public static final String[] ServiceFieldsJsonDetail = new String[]{
            "JobID",//0
            "JobNumber",
            "Asset",
            "Date",
            "JobStatus",
            "ScheduledDate",//5
            "ActualStartTime",
            "ActualEndtime",
            "Duration",//8
            "EstimateStartTime",
            "EstimateEndTime",
            "ActualEndTime",//11
            "ActualDuration"
    };
    public static final String ServiceJobDetailsPHP = "KPIService/GetServiceJobDetails";
    public static final String ServiceJobDetailsTag = "GetServiceJobDetails";
    public static final String[] ServiceJobDetailsKeys = new String[]{
            "JobID"
    };
    public static final String[] ServiceJobDetailsJsonn = new String[]{
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "AssignedToDate",
            "sjh_ActionType",
            "ActionTakenDate",
            "Status",
            "JobDetails" //{Question, Answer,Type,Remarks}
    };
    public static final String[] ServiceJobDetailsACTJson = new String[]{
            "Question",
            "Answer",
            "Type",
            "Remarks"
    };
    public static final String GetRequiredPartsPHP = "KPIService/GetRequiredParts";
    public static final String GetRequiredPartsTag = "GetRequiredParts";
    public static final String[] GetRequiredPartsKeys = new String[]{
            "JobID"
    };
    public static final String[] GetRequiredPartsJson = new String[]{
            "ServiceJobID",
            "prd_ID",
            "UOM",
            "Qty",
            "CreatedDate",
            "prd_Code",
            "prd_Name",//6
            "Remarks",
            "CategoryID",
            "BrandID"
    };
    public static final String ServiceJobInvoicePHP = "KPIService/GetServiceJobInvoice";
    public static final String ServiceJobInvoiceTag = "ServiceJobInvoice";
    public static final String[] ServiceJobInvoiceKeys = new String[]{
            "JobID"
    };
    public static final String[] ServiceJobInvoiceJson = new String[]{
            "VAT",
            "GrandTotal",
            "SubTotal",
            "ItemData"
    };

    public static final String[] ServiceJobInvoiceItemsJson = new String[]{
            "prdID",
            "prdCode",
            "prdName",
            "categoryID",
            "BrandID",
            "IsChargable",
            "UOM",
            "Qty",
            "Price",
            "LineTotal",
            "Discount"
    };
//    public static final String AssetTrackingHeaderPHP = "KPIService/SelectCusAssetTrackingHeader";
//    public static final String AssetTrackingHeaderTag = "AssetTrackingHeader";
//    public static final String[] AssetTrackingHeaderKeys = new String[]{
//            "udp_ID"
//    };

    //    public static final String[] AssetTrackingHeaderJson = new String[]{
//            "AssetTrackingID",
//            "udp_ID",
//            "CreatedDate",
//            "atm_ID",
//            "atm_Code",
//            "atm_Name",
//            "usr_ID",
//            "usr_Code",
//            "usr_Name",
//            "cus_ID",
//            "cus_Code",
//            "cus_Name",
//            "cus_NameArabic",
//            "rot_ID",
//            "rot_Code",
//            "rot_Name",
//            "rot_ArabicName",
//            "ast_ID",
//            "ast_Code",
//            "ast_Name",
//            "Image",
//            "Temp",
//            "Remarks",
//            "Images",
//            "snr_Remarks",
//            "cas_asn_ID",
//            "Status"
//    };
    public static final String AssetTrackingHeaderPHP = "KPIService/SelectCusVisitedAndNotTrackedAsset";
    public static final String AssetTrackingHeaderTag = "AssetTrackingHeader";
    public static final String[] AssetTrackingHeaderKeys = new String[]{
            "udp_ID"
    };
    public static final String[] AssetTrackingHeaderJson = new String[]{
            "atm_ID",
            "atm_Code",
            "atm_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "cus_NameArabic",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "Type",
            "aah_Name",
            "aah_Remarks",
            "aah_img",
            "aah_rsn_ID",
            "Planogram"
    };
    public static final String SelectCusAssetTrackingDetailPHP = "KPIService/SelectCusAssetTrackingDetail";
    public static final String SelectCusAssetTrackingDetailTag = "CusAssetTrackingDetail";
    public static final String[] SelectCusAssetTrackingDetailKeys = new String[]{
            "AssetTrackingID"
    };
    public static final String[] SelectCusAssetTrackingDetailJson = new String[]{
            "AssetTrackingID",
            "AssetTrackDetailID",
            "Question",
            "Answer",
            "Type",
            "Remarks",
            "qst_Name",
            "Options"
    };

    public static final String AssetAddRequestPHP = "KPIService/SelectAssetAddRequest";
    public static final String AssetAddRequestTag = "AssetAddRequest";
    public static final String[] AssetAddRequestKeys = new String[]{
            "udp_ID"
    };
    public static final String[] AssetAddRequestJson = new String[]{
            "AssetAddReqID",
            "aah_slno",
            "aah_Name",
            "aah_rsn_ID",
            "aah_Remarks",
            "aah_img",
            "udp_ID",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "CreatedDate",
            "rsn_ID",
            "rsn_Name",
            "Status"
    };
    public static final String AssetRemoveRequestPHP = "KPIService/SelectAssetRemoveRequest";
    public static final String AssetRemoveRequestTag = "AssetRemoveRequest";
    public static final String[] AssetRemoveRequestKeys = new String[]{
            "udp_ID"
    };
    public static final String[] AssetRemoveRequestJson = new String[]{
            "AssetRemoveReqID",
            "arq_asc_ID",
            "arq_Remarks",
            "arq_img",
            "atm_Code",
            "atm_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "CreatedDate",
            "rsn_ID",
            "rsn_Name",
            "rsn_Type",
            "Status"
    };


    public static final String CusAssetTrackingHeaderPHP = "ActionHistory/SelectCusAssetTrackingHeader";
    public static final String CusAssetTrackingHeaderTag = "CusAssetTrackingHeader";
    public static final String[] CusAssetTrackingHeaderKeys = new String[]{
            "udp_ID",
            "cus_ID"
    };
    public static final String[] CusAssetTrackingHeaderJson = new String[]{
            "AssetTrackingID",
            "udp_ID",
            "CreatedDate",
            "atm_ID",
            "atm_Code",
            "atm_Name",
            "usr_ID",
            "usr_Code",
            "usr_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "cus_NameArabic",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "rot_ArabicName",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "Image",
            "Temp",
            "Remarks",
            "Images",
            "snr_Remarks",
            "cas_asn_ID",
            "Status"
    };

    public static final String GettFieldServiceCountAHPHP = "AppService/SelectFieldServiceCount";
    public static final String GettFieldServiceCountAHTag = "AssetAddRequest";
    public static final String[] GettFieldServiceCountAHKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "cse_ID"


    };
    public static final String[] GettFieldServiceCountAHJson = new String[]{
            "Addreq",
            "Remreq",
            "servicereq",
            "servicejob",
            "AssetTrack"
    };


    public static final String AssetTrackingHeaderAHPHP = "ActionHistory/SelectCusAssetTrackingHeader";
    public static final String AssetTrackingHeaderAHTag = "AssetTrackingHeader";
    public static final String[] AssetTrackingHeaderAHKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] AssetTrackingHeaderAHJson = new String[]{
            "AssetTrackingID",
            "udp_ID",
            "CreatedDate",
            "atm_ID",
            "atm_Code",
            "atm_Name",
            "usr_ID",
            "usr_Code",
            "usr_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "cus_NameArabic",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "rot_ArabicName",
            "ast_ID",
            "ast_Code",
            "ast_Name",
            "Image",
            "Temp",
            "Remarks",
            "Images",
            //  "snr_Remarks",
            "cas_asn_ID",
            "Status",
            "atm_ArName",//26
            "usr_ArName",//27
            "ast_ArName",//28
            "ast_ArName",//29
            "ArRemarks"//30
    };

    public static final String GetLodTransReqApprovalHeaderStatusPHP = "LodTransReqApproval/GetLodTransReqApprovalHeaderStatus";
    public static final String GetLodTransReqApprovalHeaderStatusTag = "GetReturnApprovalStatus";
    public static final String[] GetLodTransReqApprovalHeaderStatusKeys = new String[]{
            "TransID",
            "userID"
    };
    public static final String[] GetLodTransReqApprovalHeaderStatusJson = new String[]{
            "ApprovalReason",
            "ApprovalStatus",
            "HeaderID"
    };
    public static final String GetCusDocExpiryPHP = "Master/GetCusDocExpiry";
    public static final String GetCusDocExpiryTag = "GetCusDocExpiry";
    public static final String[] GetCusDocExpiryRequestKeys = new String[]{
            "rot_ID"
    };
    public static final String[] GetCusDocExpiryJson = new String[]{
            "cusID",
            "ExpiryDate"
    };
    //   GetOpenServiceRequests
    public static final String OpenServiceRequestsPHP = "KPIService/GetOpenServiceRequests";
    public static final String OpenServiceRequestsTag = "OpenServiceRequests";
    public static final String[] OpenServiceRequestsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] OpenServiceRequestsJson = new String[]{

            "AssetID",
            "AssetRefName",
            "SerialNo",
            "cus_ID",
            "AssetMandColumns",
            "Status",
            "CreatedDate",
            "Images",
            "Remarks",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "TroubleShoots",
            "AssignedRotID",
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "AssetTypeID",
            "CreatedTime",
            "ComplaintID",
            "AssetTypeCode",
            "Complaint",
            "RequestID",
            "SerialNum",
            "ComplaintType",
            "cuscode",
            "cusname"

    };
    //   GetClosedServiceRequests
    public static final String ClosedServiceRequestsPHP = "KPIService/GetClosedServiceRequests";
    public static final String ClosedServiceRequestsTag = "ClosedServiceRequests";
    public static final String[] ClosedServiceRequestsReqKeys = new String[]{
            "rotID"
    };

    public static final String[] ClosedServiceRequestsJson = new String[]{

            "AssetID",
            "AssetRefName",
            "SerialNo",
            "cus_ID",
            "AssetMandColumns",
            "Status",
            "CreatedDate",
            "Images",
            "Remarks",
            "RespondedOn",
            "RequestCode",
            "AssetType",
            "TroubleShoots",
            "AssignedRotID",
            "AssignedRotCode",
            "AssignedRotName",
            "AssignedDate",
            "AssetTypeID",
            "CreatedTime",
            "ComplaintID",
            "AssetTypeCode",
            "Complaint",
            "RequestID",
            "SerialNum",
            "ComplaintType",
            "cuscode",
            "cusname"

    };

    public static final String GetServiceRequestsByAssetTypePHP = "KPIService/GetServiceRequestsByAssetType";
    public static final String GetServiceRequestsByAssetTypeTag = "GetServiceRequestsByAssetType";
    public static final String[] GetServiceRequestsByAssetTypeKeys = new String[]{
            "rot_ID",
            "cus_ID",
            "AssetTypeID"
    };
    public static final String[] GetServiceRequestsByAssetTypeJson = new String[]{
            "AssetID",
            "AssetRefName",
            "Complaint",
            "Remarks",
            "cus_ID",
            "Images",
            "Status",//6
            "CreatedDate",
            "RespondedOn",
            "RequestCode",
            "AssetType",//10
            "TroubleShoots",
            "CreatedTime",
            "AssetTypeID",
            "ComplaintID",
            "AssetTypeCode",
            "RequestID",
            "SerialNum",
            "ComplaintType",
            "JobCount",
            "AssetArType",//20
            "ArStatus"//21
    };

    public static final String GetAssetTypesOfServiceRequestsPHP = "KPIService/GetAssetTypesOfServiceRequests";
    public static final String GetAssetTypesOfServiceRequestsTag = "GetAssetTypesOfServiceRequests";
    public static final String[] GetAssetTypesOfServiceRequestsKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetAssetTypesOfServiceRequestsJson = new String[]{
            "AssetTypeID",
            "AssetTypeName",
            "AssetTypeCode",
            "Planogram",
            "Count",
            "AssetTypeArName"
    };
    public static final String GetVanToVanApprovalHeaderStatusPHP = "VanToVanApproval/GetVanToVanApprovalHeaderStatus";
    public static final String GetVanToVanApprovalHeaderStatusTag = "GetVanToVanApprovalHeaderStatus";
    public static final String[] GetVanToVanApprovalHeaderStatusRequestKeys = new String[]{
            "TransID",
            "UserId"
    };
    public static final String[] GetVanToVanApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus"
    };

    public static final String GetVanToVanApprovalDetailStatusPHP = "VanToVanApproval/GetVanToVanApprovalDetailStatus";
    public static final String GetVanToVanApprovalDetailStatusTag = "GetVanToVanApprovalDetailStatus";
    public static final String[] GetVanToVanApprovalDetailStatusRequestKeys = new String[]{
            "TransID",
            "UserId"
    };

    public static final String[] GetVanToVanApprovalDetailStatusJson = new String[]{
            "ApprovalStatus",
            "ApprovalHQty",
            "ApprovalLQty",
            "Item_ID"
    };

    //adv Payment Settlement Php Constants
    public static final String DocumentUploadPHP = "Invoice/PostTransactionalImage";
    public static final String DocumentUploadTag = "DocumentUpload";
    public static final String[] DocumentUploadRequestKeys = new String[]{
            "Mode",
            "InvoiceID",
            "UserID",
            "AttachType"
    };
    public static final String[] DocumentUploadJson = new String[]{
            "Mode",
            "Status"
    };

    public static final String InsDocumentPdfPHP = "Invoice/PostStampedCopyBackend";
    public static final String InsDocumentPdfTag = "InsDocumentPdf";
    public static final String[] InsDocumentPdfKeys = new String[]{
            "INV_ID"

    };

    // AR collection - customer route wise AR
    public static final String GetCustomerRouteWiseARPHP = "Invoice/GetCustomerRouteWiseAR";
    public static final String GetCustomerRouteWiseARTag = "GetCustomerRouteWiseAR";
    public static final String[] GetCustomerRouteWiseARRequestsKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetCustomerRouteWiseARJson = new String[]{
            "inv_ID",
            "inv_InvoiceID",
            "Date",
            "inv_GrandTotal",
            "InvBal",
            "cus_ID",
            "rot_ID",
            "ard_PDC_Amount",
            "DateSortColumn"
    };
    public static final String GetTransactionPHP = "Transaction/GetTransaction";
    public static final String GetTransactionTag = "GetTransaction";
    public static final String[] GetTransactionKeys = new String[]{


    };
    public static final String[] GetTransactionJson = new String[]{

    };

    //DocumentUpload AH
    public static final String DocumentUploadAHPHP = "Invoice/GetDeliveryHeader";
    public static final String DocumentUploadAHTag = "GetDeliveryHeaderAHH";
    public static final String[] DocumentUploadRequestAHKeys = new String[]{
            "rot_ID",
            "userID"
    };
    public static final String[] DocumentUploadAHJson = new String[]{
            "inv_ID",
            "inv_InvoiceID",
            "Date",
            "Time",
            "CustomerID",
            "CustomerCode",
            "CustomerName",
            "CusHeaderID",
            "CusHeaderCode",
            "CusHeaderName",
            "Type",
            "PayType",
            "PayMode",
            "ArCustomerName"

    };
    public static final String GetAllServiceJobsCountPHP = "KPIService/GetAllServiceJobsCount";
    public static final String GetAllServiceJobsCountTag = "GetAllServiceJobsCounttag";
    public static final String[] GetAllServiceJobsCountKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAllServiceJobsCountJson = new String[]{
            "All",
            "Open",
            "Resolved",
            "ActionTaken"

    };

    //Kpi Merchendising - return request completed
    public static final String GetKPIMerchReturnRequestCompletedPHP = "KPIMerchandising/GetCompletedReturnReq";
    public static final String GetKPIMerchReturnRequestCompletedTag = "GetKPIMerchReturnRequestCompleted";
    public static final String[] GetKPIMerchReturnRequestCompletedRequestKeys = new String[]{
            "rotID",
            "FromDate",
            "ToDate",
            "cusID"
    };
    public static final String[] GetKPIMerchReturnRequestCompletedJson = new String[]{
            "Request_ID",
            "InvoiceNumber",
            "RequestNumber",
            "Date",
            "ReturnType",
            "InvID",
            "CusID",
            "Status",
            "cus_Code",
            "cus_Name",
            "SubTotal",
            "Vat",
            "Total",
            "Signature",
            "Attachment",
            "Remark",
            "Time",
            "cus_ArName"
    };

    //Kpi Merchendising - return request
    public static final String GetKPIMerchReturnRequestPHP = "KPIMerchandising/GetReturnReq";
    public static final String GetKPIMerchReturnRequestTag = "GetKPIMerchReturnRequest";
    public static final String[] GetKPIMerchReturnRequestKeys = new String[]{
            "rotID",
            "FromDate",
            "ToDate",
            "cusID"
    };
    public static final String[] GetKPIMerchReturnRequestJson = new String[]{
            "Request_ID",
            "InvoiceNumber",
            "RequestNumber",
            "Date",
            "ReturnType",
            "InvID",
            "CusID",
            "Status",
            "cus_Code",
            "cus_Name",
            "SubTotal",
            "Vat",
            "Total",
            "Signature",
            "Attachment",
            "Remark",
            "Time",
            "cus_ArName"//17
    };

    // kpi merchandising dashboard customer service count

    public static final String GetCustomerServiceCountPHP = "KPIMerchandising/GetCustomerServiceCount";
    public static final String GetCustomerServiceCountTag = "GetCustomerServiceCount";
    public static final String[] GetCustomerServiceCountKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetCustomerServiceCountJson = new String[]{
            "CusNewRequestCount",
            "CreditNoteReqCount",
            "DisputeReqCount",
            "ReturnReqCount"
    };

    // kpi merchandising dashboard customer service Completed count

    public static final String GetCustomerServiceCountCompletedPHP = "KPIMerchandising/GetCustomerServiceCompletedCount";
    public static final String GetCustomerServiceCountCompletedTag = "GetCustomerServiceCompletedCount";
    public static final String[] GetCustomerServiceCountCompletedKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetCustomerServiceCountCompletedJson = new String[]{
            "CusRepondedRequestCount",
            "ApprovedCreditNoteReq",
            "ApprovedDisputeReq",
            "ApprovedReturnReq"
    };

    public static final String GetPostLodtransSignandRemarkPHP = "LodTransReqApproval/PostLodtransSignandRemark";
    public static final String GetPostLodtransSignandRemarkTag = "PostLodtransSignandRemark";
    public static final String[] GetPostLodtransSignandRemarkKeys = new String[]{
            "TransID",
            "UserID",
            "Signature",
            "Remarks"
    };
    public static final String[] GetPostLodtransSignandRemarkJson = new String[]{
            "Mode",
            "Status"
    };
    public static final String GetWebservicesPHP = "Transaction/GetWebservices";
    public static final String GetWebservicesTag = "GetWebservices";
    public static final String[] GetWebservicesKeys = new String[]{
            "rot_Type"

    };
    public static final String[] GetWebservicesJson = new String[]{
            "aws_ID",
            "asw_Code",
            "asw_Name",
            "trn_AppIndex",
            "Status",
            "aws_Tag"
    };
    public static final String GetAccessoriesServicesPHP = "Service/GetAccessories";
    public static final String GetAccessoriesServicesTag = "GetAccessories";
    public static final String[] GetAccessoriesServicesKeys = new String[]{
            "sjhID"

    };
    public static final String[] GetAccessoriesServicesJson = new String[]{
            "JobAccID",
            "AccID",
            "AccCode",
            "AccName",
            "Date",
            "Status",
            "AccArName",
            "Qty"
    };
    public static final String GetJobInventoryServicesPHP = "Service/GetJobInventory";
    public static final String GetJobInventoryServicesTag = "GetJobInventory";
    public static final String[] GetJobInventoryServicesKeys = new String[]{
            "sjhID"

    };
    public static final String[] GetJobInventoryServicesJson = new String[]{

            "IntID",
            "prdID",
            "prdName",
            "prdCode",
            "prdDesc",
            "uom",
            "qty",
            "Date",
            "Status",
            "prdArName"
    };

    //Closed customer request php
    public static final String GetClosedCustomerRequestsPHP = "p_user_ClosedRequests.php";
    public static final String GetClosedCustomerRequestsTag = "GetClosedCustomerRequests";
    public static final String[] GetClosedCustomerRequestsKeys = new String[]{
            "rotID",
            "datakey"
    };
    public static final String[] GetClosedCustomerRequestsJson = new String[]{
            "req_Code",
            "req_Description",
            "req_RequestType",
            "req_ResponseType",
            "rei_Image",
            "Status",//5
            "cust_id",
            "req_Remarks",
            "req_ResponseImage",
            "CreatedDate",
            "ArStatus",
            "req_ArResponseType"
    };
    //Closed customer request response php
    public static final String GetClosedRequestResponsePHP = "p_user_UpdateNewRequestStatus.php";
    public static final String GetClosedRequestResponseTag = "GetClosedRequestResponse";
    public static final String[] GetClosedRequestResponseRequestsKeys = new String[]{
            "req_ID",
            "datakey"

    };
    public static final String[] GetClosedRequestResponseJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };

    public static final String GetReturnRequestPHP = "ActionHistory/GetReturnRequestHeader";
    public static final String GetReturnRequestTag = "GetReturnRequestHeader";
    public static final String[] GetReturnRequestKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "cse_ID"

    };
    public static final String[] GetReturnRequestJson = new String[]{
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType",//6
            "cus_Code",
            "cus_Name",//
            "SubTotal",
            "Vat",
            "Total",
            "Signature",
            "Attachment",
            "Remark",
            "Time",
            "cus_ArName",//16
            "ArReturnType",//17
            "InvoiceType",
            "ReturnBatchSetting"
    };
    public static final String GetReturnRequestDetailPHP = "ActionHistory/GetReturnRequestDetail";
    public static final String GetReturnRequestDetailTag = "GetReturnRequestDetail";
    public static final String[] GetReturnRequestDetailKeys = new String[]{
            "RequestID"
    };
    public static final String[] GetReturnRequestDetailJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",//5
            "prd_code",
            "prd_LongDesc",
            "prd_code",
            "prd_cat_id",
            "prd_code",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_sub_ID",
            "prd_NameArabic",//14
            "prd_LongDescArabic",//15
            "prd_Image",
            "InvoiceNumber",
            "inv_ID",
            "prd_ArName",//19
            "prd_Spec",//20
            "BatchSerial",
            "Reason",
            "Image"
    };
    public static final String[] GetReturnRequestDetailBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "Quantity",
            "InvID",
            "ProductID"
    };

    //SelectPickingStatus
    public static final String SelectOrderPDFPHP = "Order/GetOrderPDF";
    public static final String SelectOrderPDFTag = "OrderPDF";
    public static final String[] SelectInvoicePDFKeys = new String[]{
            "OrderID"
    };
    public static final String[] SelectOrderPDFJson = new String[]{
            "PDFurl"
    };
    //Return request pdf
    public static final String GetReturnPDFPHP = "Return/GetReturnPDF";
    public static final String GetReturnPDFTag = "OrderPDF";
    public static final String[] GetReturnPDFRequestKeys = new String[]{
            "rtnID"
    };
    public static final String[] GetReturnPDFJson = new String[]{
            "PDFRTNurl"
    };

    public static final String RetTransAttachmentImagePHP = "Return/PostScheduledRetReqAttachment";
    public static final String RetTransAttachmentRequestImageTag = "TransAttachment";
    public static final String[] RetTransAttachmentRequestImageRequestKeys = new String[]{
            "TransID",
            "userID"

    };

    public static final String[] RetTransAttachmentRequestImageJson = new String[]{
            "Mode",
            "Status"
    };

    //kpi merchandising dashboard inventory monitoring count

    public static final String GetInventoryMonitoringCountPHP = "KPIMerchandising/GetInventoryMonitoringCount";
    public static final String GetInventoryMonitoringCountTag = "GetInventoryMonitoringCount";
    public static final String[] GetInventoryMonitoringCountKeys = new String[]{
            "rotID",
            "udpID",
            "cusID"
    };
    public static final String[] GetInventoryMonitoringCountJson = new String[]{
            "TotalOutOfStoke",
            "OutOfStokeItems",
            "OutOfStokeCustomers"
    };
    //kpi merchandising dashboard activity management count

    public static final String GetActivityManagementCountPHP = "KPIMerchandising/GetActivityManagementCount";
    public static final String GetActivityManagementCountTag = "GetActivityManagementCount";
    public static final String[] GetActivityManagementCountKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetActivityManagementCountJson = new String[]{
            "AssignedTasks",
            "AssignedSurvay",
            "NewDisplayAgreementsCount",
            "OpenCustomerActivityCount"
    };
    //Kpi Merchendising - OutOfStockItems
    public static final String GetKPIMerchOutOfStockPHP = "OutOfStock/GetOutOfStockItems";
    public static final String GetKPIMerchOutOfStockTag = "GetOutOfStockItems";
    public static final String[] GetKPIMerchOutOfStockKeys = new String[]{
            "udpID",
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchOutOfStockJson = new String[]{
            "prd_Code",
            "prd_Name",
            "prd_ID"
    };
    //Kpi Merchendising - OutOfStockCustomerItems
    public static final String GetKPIMerchOutOfStockCusPHP = "OutOfStock/GetOutOfStockCustomerByItem";
    public static final String GetKPIMerchOutOfStockCusTag = "GetOutOfStockCusItems";
    public static final String[] GetKPIMerchOutOfStockCusKeys = new String[]{
            "rotID",
            "udpID",
            "ItemID",
    };
    public static final String[] GetKPIMerchOutOfStockCusJson = new String[]{
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",
            "cse_ID",
            "cse_Start",
            "cse_End"
    };
    //Kpi Merchendising - OutOfStockCustomersBrand
    public static final String GetKPIMerchOutOfStockCustomerBrdPHP = "OutOfStock/GetOutOfStockBrandByCustomer";
    public static final String GetKPIMerchOutOfStockCustomerBrdTag = "GetOutOfStockCustomersBrd";
    public static final String[] GetKPIMerchOutOfStockCustomerBrdKeys = new String[]{
            "rotID",
            "udpID",
            "cseID",
            "ItemID"
    };
    public static final String[] GetKPIMerchOutOfStockCustomerBrdJson = new String[]{
            "brd_ID",
            "brd_Name",
            "brd_Code",
            "brd_Img",
            "HeaderID"
    };


    //Kpi Merchendising - OutOfStockCustomers
    public static final String GetKPIMerchOutOfStockCustomerPHP = "OutOfStock/GetOutOfStockHeader";
    public static final String GetKPIMerchOutOfStockCustomerTag = "GetOutOfStockHeader";
    public static final String[] GetKPIMerchOutOfStockCustomerKeys = new String[]{
            "rotID",
            "udpID"
    };
    public static final String[] GetKPIMerchOutOfStockCustomerJson = new String[]{
            "cus_ID",
            "cus_Name",
            "cus_Code",
            "DateTime"
    };
    //Kpi Merchendising - OutOfStockCustomer
    public static final String GetOutOfStockCustomerPHP = "OutOfStock/GetOutOfStockCustomer";
    public static final String GetOutOfStockCustomerTag = "GetOutOfStockCustomer";
    public static final String[] GetOutOfStockCustomerKeys = new String[]{
            "rotID",
            "udpID",
            "cusID"
    };
    public static final String[] GetOutOfStockCustomerJson = new String[]{
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",
            "cse_ID",
            "cse_Start",
            "cse_End"
    };
    //Kpi Merchendising - GetOutOfStockBrand
    public static final String GetOutOfStockBrandPHP = "OutOfStock/GetOutOfStockBrand";
    public static final String GetOutOfStockBrandTag = "GetOutOfStockCustomer";
    public static final String[] GetOutOfStockBrandKeys = new String[]{
            "rotID",
            "udpID",
            "cseID"
    };
    public static final String[] GetOutOfStockBrandJson = new String[]{
            "brd_ID",
            "brd_Name",
            "brd_Code",
            "brd_Img",
            "HeaderID"
    };
    //Kpi Merchendising - GetOutOfStockBrandByLocation
    public static final String GetOutOfStockAccessPointsPHP = "OutOfStock/GetOutOfStockAccessPointsByItem";
    public static final String GetOutOfStockAccessPointsTag = "GetOutOfStockAccessPointsByItem";
    public static final String[] GetOutOfStockAccessPointsKeys = new String[]{
            "HeaderID"
    };
    public static final String[] GetOutOfStockAccessPointsJson = new String[]{
            "LocationID",
            "LocationName",
            "LocationCode",
            "Type"
    };
    //Kpi Merchendising - GetOutOfStockItems
    public static final String GetOutOfStockGetOutOfStockItemsINPHP = "OutOfStock/GetOutOfStockItemsIN";
    public static final String GetOutOfStockGetOutOfStockItemsINTag = "GetOutOfStockGetOutOfStockItemsIN";
    public static final String[] GetOutOfStockGetOutOfStockItemsINKeys = new String[]{
            "HeaderID",
            "LocationId"
    };
    public static final String[] GetOutOfStockGetOutOfStockItemsINJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "status"
    };

    //Kpi Merchendising - OutOfStockCustomersBrand
    public static final String GetKPIMerchOutOfStockInitialAndFinalPHP = "OutOfStock/GetOutOfStockInitialAndFinalImages";
    public static final String GetKPIMerchOutOfStockInitialAndFinalTag = "GetOutOfStockInitialAndFinal";
    public static final String[] GetKPIMerchOutOfStockInitialAndFinalKeys = new String[]{
            "HeaderID",
            "LocationId"
    };
    public static final String[] GetKPIMerchOutOfStockInitialAndFinalJson = new String[]{
            "InitialImage",
            "FinalImage",
            "InitialRemark",
            "FinalRemark"
    };

    //Kpi Merchendising - ALL OutOfStock header
    public static final String GetOutOfStockHeaderPHP = "OutOfStock/GetOutOfStockHeader";
    public static final String GetOutOfStockHeaderTag = "GetOutOfStockHeader";
    public static final String[] GetOutOfStockHeaderRequestKeys = new String[]{
            "rotID",
            "udpID"
    };
    public static final String[] GetOutOfStockHeaderJson = new String[]{
            "cus_ID",
            "cus_Name",
            "cus_Code",
            "DateTime",
            "HeaderID"
    };
    //Kpi Merchendising - ALL OutOfStock brand By header
    public static final String GetOutOfStockBrandbyHeaderPHP = "OutOfStock/GetOutOfStockBrandbyHeader";
    public static final String GetOutOfStockBrandbyHeaderTag = "GetOutOfStockBrandbyHeader";
    public static final String[] GetOutOfStockBrandbyHeaderRequestKeys = new String[]{
            "HeaderID"
    };
    public static final String[] GetOutOfStockBrandbyHeaderJson = new String[]{
            "brd_ID",
            "brd_Name",
            "brd_Code",
            "brd_Img"
    };
    //Kpi Merchendising -credit note
    public static final String GetKPIMerchCreditPHP = "KPIMerchSurvey/ReqCreditNote";
    public static final String GetKPIMerchCreditTag = "GetKPIMerchCredit";
    public static final String[] GetKPIMerchCreditRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchCreditJson = new String[]{
            "cnh_Number",
            "cnh_Amount",
            "CreatedDate",
            "Status",
            "cnh_cus_ID",
            "cnh_SubTotal",
            "cnh_VAT",
            "cnh_ID"
    };
    //Kpi Merchendising -credit note completed
    public static final String GetKPIMerchCreditCompletedPHP = "KPIMerchSurvey/CompletedCreditNote";
    public static final String GetKPIMerchCreditCompletedTag = "GetKPIMerchCreditCompleted";
    public static final String[] GetKPIMerchCreditCompletedRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchCreditCompletedJson = new String[]{
            "cnh_Number",
            "cnh_Amount",
            "CreatedDate",
            "Status",
            "cnh_cus_ID",
            "cnh_SubTotal",
            "cnh_VAT",
            "cnh_ID"
    };
    //Kpi Merchendising -Dispute note
    public static final String GetKPIMerchDisputePHP = "KPIMerchSurvey/DisputeNoteReq";
    public static final String GetKPIMerchDisputeTag = "GetKPIMerchDispute";
    public static final String[] GetKPIMerchDisputeRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchDisputeJson = new String[]{
            "drh_TransID",
            "drh_Amount",
            "CreatedDate",
            "Status",
            "drh_OtherInfo",
            "drh_Remarks",
            "drh_Image",
            "DisputeType",
            "drh_cus_ID",
            "drh_ID"
    };
    //Kpi Merchendising -Dispute note completed
    public static final String GetKPIMerchDisputeCompletedPHP = "KPIMerchSurvey/DisputeNoteCompleted";
    public static final String GetKPIMerchDisputeCompletedTag = "GetKPIMerchDisputeCompleted";
    public static final String[] GetKPIMerchDisputeCompletedRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchDisputeCompletedJson = new String[]{
            "drh_TransID",
            "drh_Amount",
            "CreatedDate",
            "Status",
            "drh_OtherInfo",
            "drh_Remarks",
            "drh_Image",
            "DisputeType",
            "drh_cus_ID",
            "drh_ID"
    };
    public static final String GetAssignedSurveyPHP = "KPIMerchSurvey/GetAssignedSurvey";
    public static final String GetAssignedSurveyTag = "GetAssignedSurvey";
    public static final String[] GetAssignedSurveyKeys = new String[]{
            "rotID",
            "cusID"


    };
    public static final String[] GetAssignedSurveyJson = new String[]{
            "srm_Name",
            "TotalCustomers",
            "srm_ID"
    };
    public static final String GetAssignedSurveyCustomerPHP = "KPIMerchSurvey/GetAssignedSurveyCustomer";
    public static final String GetAssignedSurveyCustomerTag = "GetAssignedSurveyCustomer";
    public static final String[] GetAssignedSurveyCustomerKeys = new String[]{
            "rotID",
            "srm_ID",
            "cusID"


    };
    public static final String[] GetAssignedSurveyCustomerJson = new String[]{
            "srm_Name",
            "cus_Code",
            "cus_Name",
            "CreatedDate",
            "srm_Number",
            "Status"
    };
    //Kpi Merchendising - SurveyDetail
    public static final String GetKPIMerchSurveyDetailPHP = "KPIService/GetSurveyDetail";
    public static final String GetKPIMerchSurveyDetailTag = "GetSurveyDetail";
    public static final String[] GetKPIMerchSurveyDetailKeys = new String[]{
            "SurveyHeaderID"
    };
    public static final String[] GetKPIMerchSurveyDetailJson = new String[]{
            "SurveyHeaderID",
            "SurveyDetailID",
            "Question",
            "Answer",
            "Type",
            "Remarks",
            "qst_Name",
            "Options"
    };
    public static final String GetCompletedSurveyPHP = "KPIMerchSurvey/GetCompletedSurvey";
    public static final String GetCompletedSurveyTag = "GetCompletedSurvey";
    public static final String[] GetCompletedSurveyKeys = new String[]{
            "rotID",
            "cusID"


    };
    public static final String[] GetCompletedSurveyJson = new String[]{
            "srm_Name",
            "TotalCustomers",
            "srm_ID",
            "Date"
    };
    public static final String GetCompletedSurveyCustomerPHP = "KPIMerchSurvey/GetCompletedSurveyCustomer";
    public static final String GetCompletedSurveyCustomerTag = "GetCompletedSurveyCustomer";
    public static final String[] GetCompletedSurveyCustomerKeys = new String[]{
            "rotID",
            "srm_ID",
            "cusID"
    };
    public static final String[] GetCompletedSurveyCustomerJson = new String[]{
            "srm_Name",
            "cus_Code",
            "cus_Name",
            "CreatedDate",
            "srm_Number",
            "Status",
            "srh_ID"
    };
    public static final String GetActivityManagementCountCompletedPHP = "KPIMerchandising/GetActivityManagementCompletedCount";
    public static final String GetActivityManagementCountCompletedTag = "GetActivityManagementCompletedCount";
    public static final String[] GetActivityManagementCountCompletedKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetActivityManagementCountCompletedJson = new String[]{
            "CompletedTasks",
            "CompletedSurvay",
            "ActiveDisplayAgreementsCount",
            "CompletedCustomerActivityCount"
    };

    //Kpi Merchendising - AssignedTasks
    public static final String GetKPIMerchAssignedTasksPHP = "KPIMerchandising/GetTasks";
    public static final String GetKPIMerchAssignedTasksTag = "GetAssignedTasks";
    public static final String[] GetKPIMerchAssignedTasksKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetKPIMerchAssignedTasksJson = new String[]{
            "cst_ID",
            "cst_cus_ID",
            "cst_brd_ID",
            "cst_Name",
            "CreatedDate",
            "DueDate",
            "cst_Status",
            "cst_cus_Name",
            "cst_brd_Name",
            "cst_Desc",
            "cst_ReferenceImage",
            "Image",
            "Remarks"

    };
    //Kpi Merchendising - CompletedTasks
    public static final String GetKPIMerchCompletedTasksPHP = "KPIMerchandising/GetCompletedTasks";
    public static final String GetKPIMerchCompletedTasksTag = "GetCompletedTasks";
    public static final String[] GetKPIMerchCompletedTasksKeys = new String[]{
            "rotID",
            "cusID"

    };
    public static final String[] GetKPIMerchCompletedTasksJson = new String[]{
            "cst_ID",
            "cst_cus_ID",
            "cst_brd_ID",
            "cst_Name",
            "CreatedDate",
            "DueDate",
            "cst_Status",
            "cst_cus_Name",
            "cst_brd_Name",
            "cst_Desc",
            "cst_ReferenceImage",
            "Image",
            "Remarks"

    };

    //DisplayAgreement
    public static final String GetDisplayAgreementPHP = "DispAgreement/GetDispAgreements";
    public static final String GetDisplayAgreementTag = "DisplayAgreement";
    public static final String[] GetDisplayAgreementRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetDisplayAgreementDetailJson = new String[]{
            "dag_ID",
            "dag_Number",
            "dag_Type",
            "dag_StartDay",
            "dag_EndDay",
            "dag_Status",
            "Date"
    };
    //ActiveDisplayAgreement
    public static final String GetActiveDisplayAgreementPHP = "DispAgreement/GetActiveDispAgreements";
    public static final String GetActiveDisplayAgreementTag = "ActiveDisplayAgreement";
    public static final String[] GetActiveDisplayAgreementRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetActiveDisplayAgreementDetailJson = new String[]{
            "dag_ID",
            "dag_Number",
            "dag_Type",
            "dag_StartDay",
            "dag_EndDay",
            "dag_Status",
            "Date"
    };
    //Merchandising Customer Request Details
    public static final String GetCustomerRequestDetailPHP = "KPIMerchSurvey/CustomerRequestDetail";
    public static final String GetCustomerRequestDetailTag = "CustomerRequest";
    public static final String[] GetCustomerRequestDetailKeys = new String[]{
            "req_ID"
    };
    public static final String[] GetCustomerRequestDetailsJson = new String[]{
            "req_Type",
            "req_Remark",
            "req_Image",
            "req_Desc",
            "resp_Image",
            "res_Type"
    };
    //Merchandising Customer Request
    public static final String GetCustomerRequestPHP = "KPIMerchSurvey/CustomerRequest";
    public static final String GetCustomerRequestTag = "CustomerRequest";
    public static final String[] GetCustomerRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetCustomerRequestDetailJson = new String[]{
            "req_TransID",
            "req_Code",
            "rqt_Name",
            "CreatedDate",
            "Status",
            "req_ID",
            "cus_ID"
    };
    //Merchandising Customer Request
    public static final String GetRespondedCustomerRequestPHP = "KPIMerchSurvey/RespondedCustomerRequest";
    public static final String GetRespondedCustomerRequestTag = "RespondedCustomerRequest";
    public static final String[] GetRespondedCustomerRequestKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetRespondedCustomerRequestDetailJson = new String[]{
            "req_TransID",
            "req_Code",
            "rqt_Name",
            "CreatedDate",
            "Status",
            "req_ID",
            "cus_ID"
    };

    //Kpi Merchendising - OpenCustomerActivityDetail
    public static final String GetKPIMerchOpenCustomerDetailActivityPHP = "KPIMerchSurvey/GetOpenCustomerActivityDetail";
    public static final String GetKPIMerchOpenCustomerDetailActivityTag = "GetOpenCustomerActivity";
    public static final String[] GetKPIMerchOpenCustomerDetailActivityKeys = new String[]{
            "cad_cah_ID",
            "cusID"
    };
    public static final String[] GetKPIMerchOpenCustomerDetailActivityJson = new String[]{
            "cad_ID",
            "cad_Code",
            "cad_Name",
            "cad_Description",
            "cad_Type",
            "cad_DueDate",
            "cad_ReferenceImage",
            "cad_CaptureImage",
            "cad_Remarks",
            "cad_SortOrder",
            "CreatedDate",
            "Status",
            "Date"
    };


    //Kpi Merchendising - CompletedCustomerActivity
    public static final String GetKPIMerchCompletedCustomerActivityPHP = "KPIMerchSurvey/GetCompletedCustomerActivity";
    public static final String GetKPIMerchCompletedCustomerActivityTag = "GetCompletedCustomerActivity";
    public static final String[] GetKPIMerchCompletedCustomerActivityKeys = new String[]{
            "rot_ID",
            "cusID"
    };
    public static final String[] GetKPIMerchCompletedCustomerActivityJson = new String[]{
            "cah_Code",
            "cah_Name",
            "cah_Description",
            "cah_StartDate",
            "cah_EndDate",
            "cus_Code",
            "cus_Name",
            "rot_Code",
            "rot_Name",
            "Status",
            "TransDate",
            "cah_ID",
            "DetailCount",
    };
    //Kpi Merchendising - CompletedCustomerActivityDetail
    public static final String GetKPIMerchCompletedCustomerDetailActivityPHP = "KPIMerchSurvey/GetCompletedCustomerActivityDetail";
    public static final String GetKPIMerchCompletedCustomerDetailActivityTag = "GetCompletedCustomerActivity";
    public static final String[] GetKPIMerchCompletedCustomerDetailActivityKeys = new String[]{
            "cad_cah_ID"
    };
    public static final String[] GetKPIMerchCompletedCustomerDetailActivityJson = new String[]{
            "cad_ID",
            "cad_Code",
            "cad_Name",
            "cad_Description",
            "cad_Type",
            "cad_DueDate",
            "cad_ReferenceImage",
            "cad_CaptureImage",
            "cad_Remarks",
            "cad_SortOrder",
            "CreatedDate",
            "Status",
            "Date"
    };
    //Kpi Merchendising - OpenCustomerActivity
    public static final String GetKPIMerchOpenCustomerActivityPHP = "KPIMerchSurvey/GetOpenCustomerActivity";
    public static final String GetKPIMerchOpenCustomerActivityTag = "GetOpenCustomerActivity";
    public static final String[] GetKPIMerchOpenCustomerActivityKeys = new String[]{
            "rot_ID",
            "cusID"
    };
    public static final String[] GetKPIMerchOpenCustomerActivityJson = new String[]{
            "cah_Code",
            "cah_Name",
            "cah_Description",
            "cah_StartDate",
            "cah_EndDate",
            "cus_Code",
            "cus_Name",
            "rot_Code",
            "rot_Name",
            "Status",
            "TransDate",
            "cah_ID",
            "DetailCount",
            "CompletedDetailCount"
    };
    //SelectPickingStatus
    public static final String SelectLoadReqPDFPHP = "LodTransReqApproval/GetLoadTranferPDF";
    public static final String SelectLoadReqPDFTag = "LoadPDF";
    public static final String[] SelectLoadReqPDFKeys = new String[]{
            "LoadID"
    };
    public static final String[] SelectLoadReqPDFJson = new String[]{
            "PDFurl",
            "Status"
    };

    public static final String PostInvReconfApprovalPHP = "InvReconfAppr/PostInvReconfApproval";
    public static final String PostInvReconfApprovalTag = "PostInvReconfApproval";
    public static final String[] PostInvReconfApprovalKeys = new String[]{
            "UdpID",
            "RotID",
            "UsrID",
            "CreatedDate",
            "TransID",
            "Json",//{PrdID ,HUOM ,HQTY ,LUOM ,LQTY ,PhyHUOM ,PhyHQTY , PhyLUOM , PhyLQTY ,DescHUOM ,DescHQTY,DescLUOM ,DescLQTY ,Isvanstockitms ,IsExcessOrShortage}
            "CompanyCode",
            "JsonBatch"

    };
    public static final String[] PostInvReconfApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "TransID"
    };

    public static final String GetInvTransReqApprovalHeaderStatusPHP = "InvReconfAppr/GetInvReconfApprHeaderStatus";
    public static final String GetInvTransReqApprovalHeaderStatusTag = "GetReturnApprovalStatus";
    public static final String[] GetInvTransReqApprovalHeaderStatusKeys = new String[]{
            "TransID",
            "UserId"
    };
    public static final String[] GetInvTransReqApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus"
    };

    public static final String GetInvReconfApprovalStatusPHP = "InvReconfAppr/GetInvReconfApprovalStatus";
    public static final String GetInvReconfApprovalStatusTag = "ApprovalLoadTransferGood";
    public static final String[] GetInvReconfApprovalStatusKeys = new String[]{
            "TransID",
            "UserId"
    };
    public static final String[] GetInvReconfApprovalStatusJson = new String[]{
            "ApprovalStatus",
            "Products",
            "ReasonID",
            "HeaderId"
    };

    public static final String PostMustSellApprovalPHP = "MustSell/PostMustSellApproval";
    public static final String PostMustSellApprovalTag = "PostMustSellApproval";
    public static final String[] PostMustSellApprovalKeys = new String[]{
            "UserId",
            "Status",
            "JSONString",
            "udpID",
            "rotID",
            "ReqID",
            "Type",
            "cus_ID",
            "JsonBatch",
            "CompanyCode",
            "cseID"


    };
    public static final String[] PostMustSellApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransID"
    };
    //SelectCouponCollectionHeader

    public static final String GetSelectCouponCollectionHeaderPHP = "Coupon/SelectCouponCollectionHeader";
    public static final String GetSelectCouponCollectionHeaderTag = "SelectCouponCollectionHeader";
    public static final String[] GetSelectCouponCollectionHeaderKeys = new String[]{
            "rot_ID"
    };
    public static final String[] GetSelectCouponCollectionHeaderJson = new String[]{
            "cph_ID",
            "cph_Number",
            "cph_rot_ID",
            "Date",
            "Time",
            "Status"
    };

    //SelectCouponCollectionDetail
    public static final String GetSelectCouponCollectionDetailPHP = "Coupon/SelectCouponCollectionDetail";
    public static final String GetSelectCouponCollectionDetailTag = "SelectCouponCollectionDetail";
    public static final String[] GetSelectCouponCollectionDetailKeys = new String[]{
            "cph_ID"
    };
    public static final String[] GetSelectCouponCollectionDetailJson = new String[]{
            "cpd_ID",
            "cpd_cph_ID",
            "cpd_cpm_ID",
            "cpm_Code",
            "cpm_Name",
            "cpd_HigherQty",
            "cpd_AdjHigherQty",
            "cpd_FinalHigherQty",
            "Status",
            "BookDetail",
            "ItemDetail",
            "cpm_Price",
            "cpm_NoOfLeaf",
            "cpm_Image",
            "cpm_ArName"
    };

    public static final String[] GetSelectCouponCollectionBookJson = new String[]{
            "cpb_ID",
            "cpb_cph_ID",
            "cpb_cpd_ID",
            "cpb_BookNumber",
            "Status",
            "IsChecked",
            "LeafDetail"
    };
    public static final String[] GetSelectCouponCollectionBookLeafJson = new String[]{
            "cbl_ID",
            "cbl_cph_ID",
            "cbl_cpd_ID",
            "cbl_cpb_ID",
            "cbl_LeafNumber",
            "Status",
            "IsCheckedLeaf"
    };
    public static final String[] GetSelectCouponCollectionItemJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "cpm_Price"
    };

//    //ConfirmCouponCollection
//    public static final String GetSelectConfirmCouponCollectionPHP = "Coupon/ConfirmCouponCollection";
//    public static final String GetConfirmCouponCollectionTag = "ConfirmCouponCollection";
//    public static final String[] GetConfirmCouponCollectionKeys = new String[]{
//            "cpd_cph_ID" ,
//            "CouponDetailXML",  //{ cpd_ID, cpd_HigherQty, cpd_AdjHigherQty , cpd_FinalHigherQty } ,
//            "CouponBookXML",
//            "UserID",
//            "CompanyCode"
//    };
//    public static final String[] GetConfirmCouponCollectionJson = new String[]{
//            "Res",
//            "Title",
//            "Descr"
//    };

    //ConfirmCouponCollection
    public static final String GetSelectConfirmCouponCollectionPHP = "Coupon/UpdateCouponCollection";
    public static final String GetConfirmCouponCollectionTag = "ConfirmCouponCollection";
    public static final String[] GetConfirmCouponCollectionKeys = new String[]{
            "cpd_cph_ID",
            "CouponDetailXML",  //{ cpd_ID, cpd_HigherQty, cpd_AdjHigherQty , cpd_FinalHigherQty } ,
            "CouponBookXML",  //{cpb_ID,cpd_ID,IsChecked}
            "UserID",
            "emp_ID",
            "Status",
            "CompanyCode"

    };
    public static final String[] GetConfirmCouponCollectionJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //ConfirmCouponReturn
    public static final String GetSelectConfirmReturnCouponCollectionPHP = "Coupon/ConfirmReturnCouponCollection";
    public static final String GetConfirmReturnCouponCollectionTag = "ConfirmReturnCouponCollection";
    public static final String[] GetConfirmReturnCouponCollectionKeys = new String[]{
            "rot_ID",
            "CouponDetailXML",  //{ cpm_ID, HigherQty, AdjHigherQty , FinalHigherQty ,OffloadQty }
            "CouponBookXML",    //{cpm_ID,cpb_ID}
            "UserID",
            "CompanyCode"
    };
    public static final String[] GetConfirmReturnCouponCollectionJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    //ConfirmCouponIssue
    public static final String GetConfirmCouponIssuePHP = "Coupon/ConfirmCouponIssue";
    public static final String GetConfirmCouponIssueTag = "ConfirmCouponIssue";
    public static final String[] GetConfirmCouponIssueKeys = new String[]{
            "cus_ID",
            "udp_ID",
            "UserID",
            "CouponBookXML",//{ cpm_ID , cpb_ID}
            "ReceiptImg1",
            "ReceiptImg2",
            "CompanyCode",
            "rot_ID",
            "cse_ID"

    };
    public static final String[] GetConfirmCouponIssueJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    //ConfirmCouponSales
    public static final String GetInsSalesInvoicePHP = "Coupon/InsSalesInvoice";
    public static final String GetInsSalesInvoiceTag = "InsSalesInvoice";
    public static final String[] GetInsSalesInvoiceKeys = new String[]{
            "sal_rot_ID",
            "sal_cus_ID",
            "sal_usr_ID",
            "sal_udp_ID",
            "sal_cse_ID",
            "sal_number",
            "CreatedDate",
            "sal_SubTotal",
            "sal_VAT",
            "sal_TotalPaidAmount",
            "CreationMode",
            "inv_Discount",
            "inv_SubTotal_WO_Discount",
            "SalesItemDetailXML",
            "CouponBookLeafXML",//{ cpb_ID , cpl_ID}
            "CouponReturnXML", //{ itmID , Qty ,prd_SecurityDepositAmount}
            "CashDepositAmount",
            "CashDepositType",
            "CashDepositImage",
            "CompanyCode",
            "SecurityDepositXML" //{csd_cpm_ID,csd_prd_ID,csd_Qty,csd_prd_SecurityDeposit,csd_LineTotal,prd_SecurityDepositAmount}
    };
    public static final String[] GetInsSalesInvoiceJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    //SelectCustomerCouponDetail
    public static final String GetSelectCustomerCouponDetailPHP = "Coupon/SelectCustomerCouponDetail";
    public static final String GetSelectCustomerCouponDetailTag = "SelectCustomerCouponDetail";
    public static final String[] GetSelectCustomerCouponDetailKeys = new String[]{
            "rot_ID",
            "userID"

    };
    public static final String[] GetSelectCustomerCouponDetailJson = new String[]{
            "cac_ID",
            "cac_cus_ID",
            "cac_cpm_ID",
            "cac_cpb_ID",
            "cac_cpl_ID"
    };




    public static final String GetMustSellApprovalStatusPHP = "MustSell/MustSellApprovalStatus";
    public static final String GetMustSellApprovalStatusTag = "MustSellApprovalStatus";
    public static final String[] GetMustSellApprovalStatusKeys = new String[]{
            "TransID",

    };
    public static final String[] GetMustSellApprovalStatusJson = new String[]{
            "Status",
            "HeaderID"

    };
    //    Multiple Invoice
    public static final String GetMultipleInvoiceItemPHP = "Return/GetMultipleInvoiceItem";
    public static final String GetMultipleInvoiceItemTag = "MultipleInvoiceItem";
    public static final String[] GetMultipleInvoiceItemKeys = new String[]{
            "Rot_ID",
            "Cus_ID"
    };
    public static final String[] GetMultipleInvoiceItemJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "prd_IsBatchItem", //12
            "prd_ArName"
    };

    public static final String GetReturnItemInvoicePHP = "Return/GetReturnItemInvoice";
    public static final String GetReturnItemInvoiceTag = "ReturnItemInvoice";
    public static final String[] GetReturnItemInvoiceKeys = new String[]{
            "prd_ID",
            "rot_ID"

    };
    public static final String[] GetReturnItemInvoiceJson = new String[]{
            "rrh_inv_ID",
            "inv_InvoiceID"
    };
    public static final String[] GetReturnItemInvoiceBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "itm_ID",
            "inv_ID"
    };
    public static final String GetMultipleInvoiceItemDetailPHP = "Return/GetMultipleInvoiceItemDetail";
    public static final String GetMultipleInvoiceItemDetailTag = "MultipleInvoiceItemDetail";
    public static final String[] GetMultipleInvoiceItemDetailKeys = new String[]{
            "invID",
            "prdID"

    };
    public static final String[] GetMultipleInvoiceItemDetailJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "rrd_HUOM",
            "rrd_HQty",
            "rrd_LUOM",
            "rrd_LQty",
            "rrd_HigherPrice",
            "rrd_LowerPrice",
            "rrd_LineTotal",
            "rrd_Vat",
            "rrd_GrandTotal",
            "prd_IsBatchItem",//12
            "BatchSerial"  //13

    };
    public static final String[] GetMultipleInvoiceItemDetaileBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "itm_ID",
            "inv_ID"
    };

    public static final String InsMultipleInvReturnReqPHP = "Return/InsMultipleInvReturnReq";
    public static final String InsMultipleInvReturnReqTag = "InsMultipleInvReturnReq";
    public static final String[] InsMultipleInvReturnReqKeys = new String[]{
            "rotid",
            "cusid",
            "subtotal",
            "Amount",
            "usrid",
            "Detaildata",
            "cseID",
            "udpID",
            "Type",
            "InvId",
            "BatchData",
            "CompanyCode",
            "ReturnBatchSetting"

    };
    public static final String[] InsMultipleInvReturnReqJson = new String[]{
            "Mode",
            "Status",
            "ReqID"

    };

    //UnSceduledCustomer Approval
    public static final String GetUnshceduledCusVisitApprovalPHP = "UnshceduledCusVisitApproval/InsUnshceduledCusVisitApproval";
    public static final String GetUnshceduledCusVisitApprovalTag = "MultipleInvoiceItem";
    public static final String[] GetUnshceduledCusVisitApprovalKeys = new String[]{
            "rotID",
            "cusID",
            "usrID",
            "CompanyCode",
            "ReasonID"

    };
    public static final String[] GetUnshceduledCusVisitApprovalJson = new String[]{
            "Status",
            "Res"

    };


    //UnSceduledCustomer Approval Status
    public static final String GetUnscheduledVisitApprovalStatusPHP = "UnshceduledCusVisitApproval/GetUnscheduledVisitApprovalStatus";
    public static final String GetUnscheduledVisitApprovalStatusTag = "MultipleInvoiceItem";
    public static final String[] GetUnscheduledVisitApprovalStatusKeys = new String[]{
            "rotID",
            "cusID",

    };
    public static final String[] GetUnscheduledVisitApprovalStatusJson = new String[]{
            "Status"

    };

    public static final String InsDeliveryNoteCancelPHP = "OrderCancel/CancelDelOrder";
    public static final String InsDeliveryNoteCancelTag = "DeliveryNoteCancel";
    public static final String[] InsDeliveryNoteCancelKeys = new String[]{
            "Status_Value",
            "OrdId",
            "UserId"
    };
    public static final String[] InsInsDeliveryNoteCancelJson = new String[]{
            "Res",
            "Desc"
    };
    public static final String InsLoadoutEmptyBottlesPHP = "Coupon/InsLoadoutEmptyBottles";
    public static final String InsLoadoutEmptyBottlesTAG = "InsLoadoutEmptyBottles";
    public static final String[] InsLoadoutEmptyBottlesKey = new String[]{
            "rot_ID",
            "usr_ID",
            "udp_ID",
            "CouponLoadoutEmptyBottles",
            "CompanyCode",
            "TransID"
    };
    public static final String[] InsLoadoutEmptyBottlesJSON = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    public static final String InsLoadTransferEmptyBottlesPHP = "Coupon/InsLoadTransferEmptyBottles";
    public static final String InsLoadTransferEmptyBottlesTAG = "InsLoadTransferEmptyBottles";
    public static final String[] InsLoadTransferEmptyBottlesKey = new String[]{
            "rot_ID",
            "usr_ID",
            "udp_ID",
            "CouponLoadTransferEmptyBottles",
            "CompanyCode"
    };
    public static final String[] InsLoadTransferEmptyBottlesJSON = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //Insert Stk Picking Php Constants
    public static final String CouponReturnEmptyBottlesPHP = "Coupon/InsCouponReturnEmptyBottles";
    public static final String CouponReturnEmptyBottlesTag = "ReturnEmptyBottles";
    public static final String[] CouponReturnEmptyBottlesRequestKeys = new String[]{
            "rot_ID",
            "cus_ID",
            "usr_ID",
            "udp_ID",
            "cse_ID",
            "CouponReturnEmptyBottles",
            "CompanyCode",
            "cre_TransactionId"
    };
    public static final String[] CouponReturnEmptyBottlesJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // Reason Php Constants
    public static final String ReturnPendingDataPHP = "Coupon/GetReturnPendingData";
    public static final String ReturnPendingDataTag = "RBCount";
    public static final String[] ReturnPendingDataRequestKeys = new String[]{
            "rot_ID"
    };
    public static final String[] ReturnPendingDataJson = new String[]{
            "CusId",
            "CusCode",
            "CusName",
            "PrdId",
            "PrdCode",
            "PrdName",
            "TotalSalesQty",
            "TotalReturnQty",
            "NetSalesQty"

    };

    public static final String PostEmptyBottleApprovalPHP = "Coupon/PostEmptyBottleApproval";
    public static final String PostEmptyBottleRequestApprovalTag = "PostReturnRequestApproval";
    public static final String[] PostEmptyBottleRequestApprovalKeys = new String[]{
            "UserId",
            "RotId",
            "CusId",
            "JSONString", // =>prdID, RtnQty ,ColQty
            "CompanyCode"
    };

    public static final String[] PostEmptyBottleRequestApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "ReturnId"

    };

    public static final String GetEmptyBottleApprovalStatusPHP = "Coupon/GetEmptyBottleApproveHeaderStatus";
    public static final String GetEmptyBottleApprovalStatusTag = "GetReturnEmptyBottleApprovalStatus";
    public static final String[] GetEmptyBottleApprovalStatusKeys = new String[]{
            "CusId",
            "RotId",
            "ReturnId"
    };
    public static final String[] GetEmptyBottleApprovalStatusJson = new String[]{
            "ApprovalStatus"
    };

    public static final String GetEmptyBottleApprovalItemStatusPHP = "Coupon/GetEmptyBottleDetApprovalStatus";
    public static final String GetEmptyBottleApprovalItemStatusTag = "GetEmptyBottleApprovalItemStatus";
    public static final String[] GetEmptyBottleApprovalItemStatusKeys = new String[]{
            "CusId",
            "RotId",
            "ReturnId"
    };
    public static final String[] GetEmptyBottleApprovalItemStatusJson = new String[]{
            "ApprovalStatus",
            "ProductId",
            "ReasonID"

    };
    //Coupon master

    public static final String GetCouponMasterDetailsPHP = "Coupon/CouponMasterDetails";
    public static final String GetCouponMasterDetailsTag = "CouponMasterDetails";
    public static final String[] GetCouponMasterDetailsKeys = new String[]{

    };
    public static final String[] GetCouponMasterDetailsJson = new String[]{
            "cpm_ID",
            "cpm_Code",
            "cpm_Name",
            "cpm_NoOfLeaf",
            "cpm_Price",
            "ItemDet",
            "cpm_Image",
            "cpm_ArName",
            "cpm_LeafPrice"
    };

    public static final String[] GetCouponMasterItemDetailsJson = new String[]{
            "cpt_prd_ID",
            "cpt_cpm_ID",
            "prd_Code",
            "prd_Name",
            "pru_Price"
    };

    public static final String GetCustomerCouponDetailPHP = "Coupon/SelectCustomerCouponDetail";
    public static final String GetCustomerCouponDetailTag = "CustomerCouponDetail";
    public static final String[] GetCustomerCouponDetailKeys = new String[]{
            "rot_ID",
            "userID"
    };
    public static final String[] GetCustomerCouponDetailJson = new String[]{
            "cac_ID",
            "cac_cus_ID",
            "cac_cpm_ID",
            "cac_cpb_ID",
            "cpm_Code",
            "cpm_Name",
            "cpb_BookNumber",
            "BookStatus",
            "LeafDetail"

    };

    public static final String InsFreeSampleApprovalPHP = "Order/PostFreeSampleApproval";
    public static final String InsFreeSampleApprovalTag = "FreeSampleApproval";
    public static final String[] InsFreeSampleApprovalKeys = new String[]{
            "UserId",
            "RotId",
            "CusId",
            "OrderID",
            "UdpId",
            "JSONString",//[PrdID,HigherQty,HigherUOM,LowerQty,LowerUOM]
            "CompanyCode",
            "cseID"

    };
    public static final String[] InsFreeSampleApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "ReturnId"

    };

    public static final String GetFreeSampleApprovalHeaderStatusPHP = "Order/GetFreeSampleApprovalHeaderStatus";
    public static final String GetFreeSampleApprovalHeaderStatusTag = "FreeSampleApprovalHeaderStatus";
    public static final String[] GetFreeSampleApprovalHeaderStatusKeys = new String[]{
            "CusId",
            "RotId",
            "ReturnId"

    };
    public static final String[] GetFreeSampleApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus",
            "HeaderID"

    };

    public static final String GetFreeSampleApprovalDetailStatusPHP = "Order/GetFreeSampleApprovalDetailStatus";
    public static final String GetFreeSampleApprovalDetailStatusTag = "FreeSampleApprovalDetailStatus";
    public static final String[] GetFreeSampleApprovalDetailStatusKeys = new String[]{
            "CusId",
            "RotId",
            "ReturnId"

    };
    public static final String[] GetFreeSampleApprovalDetailStatusJson = new String[]{
            "ApprovalStatus",
            "ProductId",
            "ReasonID"

    };
    //Planogram in merchandising
    public static final String GetPlanogramDetailsPHP = "PlanogramService/SelectPlanogramMasterView";
    public static final String GetPlanogramDetailsTag = "GetPlanogramDetails";
    public static final String[] GetPlanogramDetailsKeys = new String[]{
            "rot_ID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] GetPlanogramDetailsJson = new String[]{
            "plg_ID",
            "plg_Code",
            "plg_Name",
            "plg_Image",
            "plg_Remarks",
            "cus_Code",
            "cus_Name",
            "Date",
            "plg_ArName",
            "cus_ArName",
            "plt_Remarks",
            "plt_Image",
            "status"
    };

    //Planogram insertion in merchandising

    public static final String PostPlanogramImagePHP = "PlanogramService/PostPlanogramImage";
    public static final String PostPlanogramImageTag = "PostPlanogramImage";
    public static final String[] PostPlanogramImageKeys = new String[]{
            "UserID",
            "Remarks",
            "ResponseId",
            "UdpId",
            "CusId",
            "CseId",
            "RouteId",
            "CompanyCode"
    };
    public static final String[] PostPlanogramImageJson = new String[]{
            "Mode",
            "Status"
    };
    //Planogram image deletion ws -  in merchandising

    public static final String DelPlanogramImagePHP = "PlanogramService/DeltPlanogramImage";
    public static final String DelPlanogramImageTag = "DelPlanogramImage";
    public static final String[] DelPlanogramImageKeys = new String[]{
            "UserID",
            "ResponseId",
            "UdpId",
            "CusId",
            "CseId",
            "RouteId",
            "Image"
    };
    public static final String[] DelPlanogramImageJson = new String[]{
            "Mode",
            "Status"
    };

    //CustomerFoc
    public static final String PostCustomerFOCApprovalPHP = "CustomerFOC/PostCustomerFOCApproval";
    public static final String PostCustomerFOCApprovalTag = "PostCustomerFOCApproval";
    public static final String[] PostCustomerFOCApprovalKeys = new String[]{
            "RotId",
            "CusId",
            "FromDate",
            "ToDate",
            "UserId",
            "Commend",
            "JSONString", //[prdID,totalqty]
            "CompanyCode",
            "UdpId",
            "CseId"
    };
    public static final String[] PostCustomerFOCApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //CustomerFocList
    public static final String PostCustomerFOCListPHP = "CustomerFOC/GetFOCList";
    public static final String PostCustomerFOCListTag = "PostCustomerFOCApproval";
    public static final String[] PostCustomerFOCListKeys = new String[]{
            "RotId",
            "CusId",
            "UserId"
    };
    public static final String[] PostCustomerFOCListJson = new String[]{
            "HeaderId",
            "FromDate",
            "ToDate",
            "Commend",
            "CreatedDate",
            "FOCListDetail",
            "Status"
//            {prdID,HUOM,HQty,LUOM,LQty,totalqty}
    };
    public static final String[] PostCustomerFOCPrdListJson = new String[]{
            "prdID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "totalqty",
            "DetailStatus"
    };



    /// LoadIn Detail web service
    public static final String LoadInDetailWebSerivcePHP = "LoadInBatch/SelectLIDetailwithBatch";
    public static final String LoadInDetailWebSerivceTag = "LoadInDetailWebSerivce";
    public static final String[] LoadInDetailWebSerivceRequestKeys = new String[]{
            "lid_lih_ID",
            "rotID"
    };
    public static final String[] LoadInDetailWebSerivceJson = new String[]{
            "lid_prd_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "lid_ID",
            "EndStock_H_UOM",
            "lod_EndStock_H_Qty",
            "EndStock_L_UOM",
            "lod_EndStock_L_Qty",
            "Fresh_H_UOM",
            "lid_HigherQty",
            "Fresh_L_UOM",
            "lid_LowerQty",
            "Final_H_UOM",
            "Final_H_Qty",
            "Final_L_UOM",
            "Final_L_Qty",
            "Adj_H_UOM",
            "Adj_L_UOM",
            "lid_AdjHigherQty",
            "lid_AdjLowerQty",
            "LI_H_UOM",
            "LI_H_Qty",
            "LI_L_UOM",
            "LI_L_Qty",
            "prd_cat_ID",
            "prd_sct_ID",
            "BatchSerial",
            "prd_IsBatchItem",
            "prd_WeighingItem",
            "prd_HighUOM_UPC",
            "prd_LowUOM_UPC"
    };
    public static final String[] SelBatchJson = new String[]{
            "Lid",
            "LIDetailID",
            "Batch",
            "ExpiryDate",
            "BaseUOM",
            "orderedQty",
            "AdjQty",
            "LIQty",
            "prdid",
            "BatchID"
    };

    //Van Stock
    public static final String SelVanStockNwPHP = "VanstockBatch/GetVanstockBatch";
    public static final String SelVanStockNwTag = "GetVanstockBatch";
    public static final String[] SelVanStockRequestNwKeys = new String[]{
            "vsn_udpID",
            "datakey"
    };
    public static final String[] SelVanStockNwJson = new String[]{
            "vsn_ID",
            "vsn_udpID",
            "vsn_rot_ID",
            "vsn_prd_ID",
            "vsn_Qty",
            "vsn_Type",
            "VanstockBatch"
    };

    //vantovan InDetailphp
    public static final String transferInDetailNwPHP = "VanToVan/SelectVanToVanTransferInDetail";
    public static final String transferInDetailNwTag = "VanToVanTransferInDetail";
    public static final String[] transferInDetailNwKeys = new String[]{
            "HeaderID"
    };
    public static final String[] transferInDetailNwJson = new String[]{
            "vvd_ID",//0
            "vvd_vvh_ID",//1
            "vvd_prd_ID",//2
            "vvd_HUOM",//3
            "vvd_LUOM",//4
            "vvd_HQty",//5
            "vvd_LQty",//6
            "BatchDetail",//7
            "prd_WeighingItem"//8
    };
    public static final String[] transferInDetailBatchNwJson = new String[]{

            "vvb_ID",            //0
            "vvb_vvh_ID",    //1
            "vvb_vvd_ID",    //2
            "vvb_Number",    //3
            "vvb_ExpiryDate",//4
            "vvb_BaseUOM",    //5
            "vvb_OrderedQty", //6
            "vvb_AdjustedQty",//7
            "vvb_LoadInQty",    //8
            "dsp_serial_id"    //8
    };

    public static final String OpeningStockNwPHP = "LoadInBatch/GetOpenStocks";
    public static final String OpeningStockNwTag = "OpeningStock";
    public static final String[] OpeningStockNwRequestKeys = new String[]{
            "rot_ID",
            "udpID",
            "usrID"
    };
    public static final String[] OpeningStockNwJson = new String[]{
            "HeaderID",
            "TransID",
            "TransDate",
            "RequestDetail",//{prd_ID,HUOM,HQty,LUOM,LQty,RequestBatch}
            //   "RequestBatch"//{lis_ID,lis_lih_ID,lis_lid_ID,lis_Number,lis_ExpiryDate,lis_BaseUOM,lis_OrderedQty,lis_AdjustedQty,lis_LoadInQty}
            //"lih_ID",
            //            "lih_TransID",
            //            "TransDate",
            //            "lid_prd_ID",
            //            "lid_OpenHigherUom",
            //            "lid_OpenHigherQty",
            //            "lid_OpenLowerUom",
            //            "lid_OpenLowerQty"


    };
    public static final String[] OpeningStockNwItemJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "Prd_WeighingItem",
            "RequestBatch",
            "prd_IsBatchItem",
            "prd_HighUOM_UPC",
            "prd_LowUOM_UPC"
    };

    public static final String[] OpeningStockNwBatchJson = new String[]{
            "lis_ID",
            "lis_lih_ID",
            "lis_lid_ID",
            "lis_Number",
            "lis_ExpiryDate",
            "lis_BaseUOM",
            "lis_OrderedQty",
            "lis_AdjustedQty",
            "lis_LoadInQty"
    };


    public static final String OpeningBadStockNwPHP = "BadReturnOpenStock/GetBadReturnOpenStock";
    public static final String OpeningBadStockNwTag = "OpeningBadStock";
    public static final String[] OpeningBadStockNwRequestKeys = new String[]{
            "rot_ID",
            "udpID",
            "usrID"
    };
    public static final String[] OpeningBadStockNwJson = new String[]{
            "lih_ID",
            "lih_TransID",
            "TransDate",
            "RequestDetail"


//            "lih_ID",
//            "lih_TransID",
//            "TransDate",
//            "prd_ID",
//            "OpenHigherUom",
//            "OpenHigherQty",
//            "OpenLowerUom",
//            "OpenLowerQty",
//            "TotalQty"

    };
    public static final String[] OpeningBadStockNwItemJson = new String[]{
            "lid_lih_ID",//0
            "lid_prd_ID",//1
            "lid_OpenHigherUom",//2
            "lid_OpenHigherQty",//3
            "lid_OpenLowerUom",//4
            "lid_OpenLowerQty",//5
            "prd_IsBatchItem",//6
            "TotalQty",//7
            "RequestBatch",//8
            "prd_WeighingItem",//9
            "prd_HighUOM_UPC",//10
            "prd_LowUOM_UPC"//11

    };

    public static final String[] OpeningBadStockNwBatchJson = new String[]{
            "lis_ID",
            "lis_lih_ID",
            "lis_lid_ID",
            "lis_Number",
            "rrb_ExpiryDate",
//            "lis_ExpiryDate",
            "lis_BaseUOM",
            "lis_OrderedQty",
            "lis_AdjustedQty",
            "lis_LoadInQty"
    };
    /// Update open stock loadin  Php Constants
    public static final String InsUpdateOpenStockLodinStatusPHP = "p_user_UpdateOpenStockLoadin.php";
    public static final String InsUpdateOpenStockLodinStatusTag = "InsUpdateOpenStockLodinStatus";
    public static final String[] InsUpdateOpenStockLodinStatusRequestKeys = new String[]{
            "lih_ID",
            "emp_ID",
            "Status",
            "rot_ID",
            "udp_ID",
            "datakey"
    };
    public static final String[] InsUpdateOpenStockLodinStatusJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };




    //Van to VAN
    public static final String vanToVanTransferCompletedDetailNwPHP = "VanToVanDetailsBatch/GetVanToVanDetailsBatch";
    public static final String vanToVanTransferCompletedDetailNwTag = "GetVanToVanDetailsBatch";
    public static final String[] vanToVanTransferCompletedDetailNwKeys = new String[]{
            "TransID",
            "datakey"
    };
    public static final String[] vanToVanTransferCompletedDetailNwJson = new String[]{
            "ItemID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "ConfirmHUOM",
            "ConfirmHQty",
            "ConfirmLUOM",
            "ConfirmLQty",
            "AdjHQty",
            "AdjLQty",
            "VanToVanBatch",
            "AdjHUOM",
            "AdjLUOM",
            "prd_WeighingItem"
    };
    public static final String[] vanToVanTransferCompletedDetailBatchNwJson = new String[]{
            "vvb_Number",
            "vvb_ExpiryDate",
            "vvb_BaseUOM",
            "vvb_OrderedQty",
            "vvb_AdjustedQty",
            "vvb_LoadInQty",
            "vvb_prd_ID",
            "vvb_vvd_ID",
            "dsp_serial_id"
    };
    public static final String TransferOutTransferDetailNwPHP = "VanToVanDetailsBatch/GetVanToVanDetailsBatch";
    public static final String TransferOutTransferDetailNwTag = "TransferOutTransferDetail";
    public static final String[] TransferOutTransferDetailNwRequestKeys = new String[]{
            "TransID",
            "datakey"
    };
    public static final String[] TransferOutTransferDetailNwJson = new String[]{
            "ItemID",//0
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "ConfirmHUOM",//5
            "ConfirmHQty",
            "ConfirmLUOM",
            "ConfirmLQty",
            "AdjHQty",//9
            "AdjLQty",
            "VanToVanBatch",
            "AdjHUOM",//12
            "AdjLUOM",//13,
            "prd_WeighingItem"
    };

    //Kpi - inventory reconfirmation header

    public static final String GetInvRecHeader = "KPIService/GetInvRecHeader";
    public static final String GetInvRecHeaderTag = "GetInvRecHeader";
    public static final String[] GetInvRecHeaderRequestKeys = new String[]{
            "rotID",
            "UserID",
            "udpId"
    };
    public static final String[] GetInvRecHeaderJson = new String[]{
            "ID",
            "TransID",
            "Date",
            "Time"
    };
    //Kpi - inventory reconfirmation detail

    public static final String GetInvReconfirmDetail = "KPIService/GetInvReconfirmDetail";
    public static final String GetInvReconfirmDetailTag = "GetInvReconfirmDetail";
    public static final String[] GetInvReconfirmDetailRequestKeys = new String[]{
            "ID"
    };
    public static final String[] GetInvReconfirmDetailJson = new String[]{
            "prd_ID",  //0
            "prd_Code",
            "prd_Name",
            "SysLowerUOM",
            "SysHigherUOM",
            "SysLowerQty",
            "SysHigherQty",
            "PhyLowerUOM",
            "PhyHigherUOM",
            "PhyLowerQty",
            "PhyHigherQty",  //10
            "ExLowerUOM",
            "ExHigherUOM",
            "ExLowerQty",
            "ExHigherQty",
            "CatID",
            "SubCatID",
            "IsNEwlyAdded",
            "prd_NameArabic",
            "prd_Spec",
            "BatchList"
    };
    public static final String[] invBatchJson = new String[]{
            "irb_prd_ID",
            "irb_BatchNum",
            "irb_BatchQty",
            "CreatedDate",
            "irb_PhyStk",
            "uom"
    };
    //Kpi - order rrquest header

    public static final String GetSalesOrders = "KPIService/GetSalesOrders";
    public static final String GetSalesOrdersTag = "GetSalesOrders";
    public static final String[] GetSalesOrdersRequestKeys = new String[]{
            "rotID",
            "Type",
            "UserID",
            "udpId"
    };
    public static final String[] GetSalesOrdersJson = new String[]{
            "ord_id",  //0
            "cus_ID",
            "cus_code",
            "cus_name",
            "cusArName",
            "OrdNO",
            "Date",
            "Time",
            "Status",
            "LPO",
            "Total",
            "ord_Discount",
            "ord_SubTotal",
            "ord_VATAmount",
            "ord_GrandTotal",
            "Void"
    };

    //Kpi - order request detail

    public static final String GetSalesOrderDetail = "KPIService/GetSalesOrderDetail";
    public static final String GetSalesOrderDetailTag = "GetSalesOrderDetail";
    public static final String[] GetSalesOrderDetailRequestKeys = new String[]{
            "ord_ID"
    };
    public static final String[] GetSalesOrderDetailJson = new String[]{
            "odd_ID",  //0
            "odd_ord_ID",
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "odd_HigherUOM",
            "odd_LowerUOM",
            "odd_HigherQty",
            "odd_LowerQty",
            "odd_HigherPrice",
            "odd_LowerPrice",
            "odd_Price",
            "odd_TotalQty",
            "prd_NameArabic"
    };

    //Kpi - AR Header

    public static final String SelectARHeader = "KPIService/SelectARHeader";
    public static final String SelectARHeaderTag = "SelectARHeader";
    public static final String[] SelectARHeaderRequestKeys = new String[]{
            "udpId",
            "rotID",
            "UserID"
    };
    public static final String[] SelectARHeaderJson = new String[]{
            "arh_ID",  //0
            "arh_ARNumber",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "Date",
            "Time",
            "arh_PayMode",
            "arh_PayType",
            "arh_CollectedAmount",
            "arh_BalanceAmount",  //10
            "arp_ChequeNo",
            "arp_ChequeDate",
            "RecImage",
            "Attachment",
            "Sign",
            "bankName",
            "Remark",
            "Status",   //18
            "TransCurrency",
            "TransAmount"
    };

    //Kpi - AR Detail

    public static final String SelectARDetail = "KPIService/SelectARDetail";
    public static final String SelectARDetailTag = "SelectARDetail";
    public static final String[] SelectARDetailRequestKeys = new String[]{
            "arh_ID"
    };
    public static final String[] SelectARDetailJson = new String[]{
            "ard_ID",  //0
            "ard_arh_ID",
            "ard_Amount",
            "ard_PDC_Amount",
            "InvoiceID",
            "InvoicedOn",
            "InvoiceAmount",
            "AmountPaid",
            "Balance"
    };
    //Kpi - invoice summary header

    public static final String GetInvoiceHeaderKPI = "KPIService/GetInvoiceHeaderKPI";
    public static final String GetInvoiceHeaderKPITag = "GetInvoiceHeaderKPI";
    public static final String[] GetInvoiceHeaderKPIKeys = new String[]{
            "udpId",
            "rotID",
            "UserID"
    };
    public static final String[] GetInvoiceHeaderKPIJson = new String[]{
            "ID",  //0
            "InvoiceNo",
            "cusName",
            "cusArName",
            "cusCode",
            "Date",
            "Time",
            "Status",
            "PaymentType",
            "Attachment",
            "PaidAmount",
            "InvAmount",
            "Balance",
            "Signature",
            "transType",
            "DocType"//15
    };
    //Kpi - invoice summary detail

    public static final String SelectInvoiceDetail = "KPIService/SelectInvoiceDetail";
    public static final String SelectInvoiceDetailTag = "SelectInvoiceDetail";
    public static final String[] SelectInvoiceDetailKeys = new String[]{
            "UserID",
            "ID"
    };
    public static final String[] SelectInvoiceDetailJson = new String[]{
            "prd_ID",  //0
            "prd_Code",
            "prd_Name",
            "LowerUOM",
            "HigherUOM",
            "LowerQty",
            "HigherQty",
            "Amount",
            "transcationtype",
            "returnType",
            "huomPrice",
            "luomPrice",
            "prdSpec",
            "BatchSerial",      //{BatchID, ind_ID, inv_ID, BatchNo, ExpiryDate, BaseUOM, OrderedQty, AdjustedQty,LoadInQty}
            "prd_NameArabic"
    };
    public static final String[] GetSelectInvoiceBatchJson = new String[]{
            "BatchID",
            "ind_ID",
            "inv_ID",
            "BatchNo",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty"
    };
    //Kpi - invoice summary detail footer section

    public static final String SelectInvoiceDetailTypeWise = "KPIService/SelectInvoiceDetailTypeWise";
    public static final String SelectInvoiceDetailTypeWiseTag = "SelectInvoiceDetailTypeWise";
    public static final String[] SelectInvoiceDetailTypeWiseKeys = new String[]{
            "ID"    //salesHeader ID
    };
    public static final String[] SelectInvoiceDetailTypeWiseJson = new String[]{
            "SalesValue",  //0
            "SalesDiscount",
            "SalesVAT",
            "SalesTotal",
            "BRValue",  //4
            "BRDiscount",
            "BRVAT",
            "BRTotal",
            "GRValue",
            "GRDiscount",
            "GRVAT",
            "GRTotal",
            "FCValue",
            "FCDiscount",
            "FCVAT",
            "FCTotal",
            "TransCurrency",//16
            "TransPaidAmount",//17
            "RecieptImg"//18
    };
    //Kpi - advance collection

    public static final String GetAdvPaymentKPI = "KPIService/GetAdvPaymentKPI";
    public static final String GetAdvPaymentKPITag = "GetAdvPaymentKPI";
    public static final String[] GetAdvPaymentKPIKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] GetAdvPaymentKPIJson = new String[]{
            "ID",  //0
            "TransID",
            "cusName",
            "cusArName",
            "cusCode",  //4
            "Date",
            "Time",
            "PaymentType",
            "PaymentMode",
            "adp_ChequeNo",
            "adp_ChequeDate",
            "RecImage",
            "Attachment",
            "Sign",
            "Remark",
            "Status",
            "BankName",
            "CollectedAmount"
    };

    //Kpi - sales summary count

    public static final String SelSalesSummeryCount = "KPIService/SelSalesSummeryCount";
    public static final String SelSalesSummeryCountTag = "SelSalesSummeryCount";
    public static final String[] SelSalesSummeryCountKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] SelSalesSummeryCountJson = new String[]{
            "TotInvoice",  //0
            "TotInvAmt", //1
            "SalesInvoice",
            "GD",
            "BD",  //4
            "FOC",
            "NoOfInvHC",
            "NoOfInvPOS",   //7
            "NoOfInvOP",
            "NoOfInvCR",
            "HCAmt",    //10
            "POSAmount",
            "OPAmt",
            "CRAmt"    //13
    };
    //Kpi - AR count

    public static final String SelARCount = "KPIService/SelARCount";
    public static final String SelARCountTag = "SelARCount";
    public static final String[] SelARCountRequestKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] SelARCountJson = new String[]{
            "HCAmt",  //0
            "POSAmount", //1
            "OPAmt",
            "CHAmt",
            "TotCollection",
            "totCount",  //5
            "HCCount",  //6
            "OPCount",   //7
            "POSCount",   //8
            "CHCount"  //9
    };
    //Kpi - Advance collection count

    public static final String SelAdvPayCount = "KPIService/SelAdvPayCount";
    public static final String SelAdvPayCountTag = "SelAdvPayCount";
    public static final String[] SelAdvPayCountKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] SelAdvPayCountJson = new String[]{
            "TotalAdvPayCount",  //0
            "TotAmt", //1
            "NoOfHC",
            "NoOfPOS",
            "NoOfOP",
            "NoOfCH",
            "HCAmt",
            "POSAmount",
            "OPAmt",
            "CHAmt"
    };
    // kpi -inv reconfirmation and van to van count
    public static final String SelInvReconAndVTVcount = "KPIService/SelInvandVAntoVanCount";
    public static final String SelInvReconAndVTVcountTag = "SelInvReconAndVTVcount";
    public static final String[] SelInvReconAndVTVcountKeys = new String[]{
            "udpId",
            "UserID",
            "rotID",
            "date"
    };
    public static final String[] SelInvReconAndVTVcountJson = new String[]{
            "IvnRecCount",  //0
            "LodTransferIn", //1
            "LoadTransferOut"
    };
    // kpi -route deliveries count
    public static final String SelDeliveriescount = "KPIService/SelDeliveryCount";
    public static final String SelDeliveriescountTag = "SelDeliveriescount";
    public static final String[] SelDeliveriescountKeys = new String[]{
            "udpId",
            "rotID",
            "date"
    };
    public static final String[] SelDeliveriescountJson = new String[]{
            "plannedDel",  //0
            "TotalDel", //1
            "TotalPD",
            "NotDel"
    };

    //Kpi - customer visit count

    public static final String SelCusVisitCount = "KPIService/SelVisitCount";
    public static final String SelCusVisitCountTag = "SelCusVisitCount";
    public static final String[] SelCusVisitCountKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] SelCusVisitCountJson = new String[]{
            "totplannedvisit",  //0
            "visited", //1
            "pending",
            "Totalactualvisits",  //3
            "planned",
            "unplanned",
            "TotProductive",  //6
            "ProductivePlanned",
            "ProductiveUnplanned",
            "totNonProductive",  //9
            "NonProdPlanned",
            "NonProdUnplanned"
    };

    //Kpi - route deliveries header

    public static final String SelDeliveryHeader = "KPIRoute/SelDeliveryHeader";
    public static final String SelDeliveryHeaderTag = "SelDeliveryHeader";
    public static final String[] SelDeliveryHeaderKeys = new String[]{
            "rotID",
            "udpId",
            "date"
    };
    public static final String[] SelDeliveryHeaderJson = new String[]{
            "ord_id",  //0
            "OrdNO", //1
            "cus_ID",
            "cus_code",  //3
            "cus_name",
            "Arcus_name",
            "Date",  //6
            "Time",
            "DelStatus",
            "paymentmode",
            "Status",
            "ArDelStatus",
            "ArStatus"
    };
    //Kpi - route deliveries detail

    public static final String SelDeliveryDetail = "KPIRoute/SelDeliveryDetail";
    public static final String SelDeliveryDetailTag = "SelDeliveryDetail";
    public static final String[] SelDeliveryDetailKeys = new String[]{
            "Ord_ID"
    };
    public static final String[] SelDeliveryDetailJson = new String[]{
            "odd_ID",  //0
            "odd_ord_ID", //1
            "prd_ID",
            "prd_Code",  //3
            "prd_Name",
            "odd_HigherUOM",
            "odd_LowerUOM",  //6
            "odd_HigherQty",
            "odd_LowerQty",
            "sold_HigherQty",
            "sold_LowerQty",
            "OrdDelStatus",
            "Arprd_Name",//12
            "ArOrdDelStatus",
            "Spec"
    };

    //Kpi - time duration count

    public static final String selTimeDurationCount = "KPIRoute/selTimeDuration";
    public static final String selTimeDurationCountTag = "selTimeDurationCount";
    public static final String[] selTimeDurationCountKeys = new String[]{
            "udpId",
            "rotID"
    };
    public static final String[] selTimeDurationCountJson = new String[]{
            "Duration",  //0
            "StartTime", //1
            "CusTime"
    };
    //Kpi - time duration detail

    public static final String selTimeDurationDetail = "KPIRoute/GetCusVisitDetails";
    public static final String selTimeDurationDetailTag = "selTimeDurationDetail";
    public static final String[] selTimeDurationDetailKeys = new String[]{
            "rotID",
            "UserID",
            "udpId"
    };
    public static final String[] selTimeDurationDetailJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "Date",
            "StartTime",
            "EndTime",
            "Duration"
    };

    //Kpi - customer visit- planned header

    public static final String SelCusPlannedVisitHeader = "KPIRoute/SelCusPlannedVisitHeader";
    public static final String SelCusPlannedVisitHeaderTag = "SelCusPlannedVisitHeader";
    public static final String[] SelCusPlannedVisitHeaderKeys = new String[]{
            "rotID",
            "UserID",
            "udpId"
    };
    public static final String[] SelCusPlannedVisitHeaderJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "SeqNo",
            "CusVisitCount",
            "Status"
    };
    //Kpi - customer visit- detail

    public static final String SelCusVisitDetail = "KPIRoute/SelCusVisitDetail";
    public static final String SelCusVisitDetailTag = "SelCusVisitDetail";
    public static final String[] SelCusVisitDetailKeys = new String[]{
            "udp_ID",
            "Cus_ID",
            "date"
    };
    public static final String[] SelCusVisitDetailJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "cusStartdatetime",
            "cusExitdatetime",
            "visitSeqNo",
            "Duration",
            "Status",
            "cse_ID"
    };
    //Kpi - customer visit- actual header

    public static final String SelCusActualVisitHeader = "KPIRoute/SelActualVisitHeader";
    public static final String SelCusActualVisitHeaderTag = "SelCusActualVisitHeader";
    public static final String[] SelCusActualVisitHeaderKeys = new String[]{
            "rotID",
            "UserID",
            "udpId",
            "date"
    };
    public static final String[] SelCusActualVisitHeaderJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "SeqNo",
            "CusVisitCount",
            "Status"
    };
    //Kpi - customer visit- productive header

    public static final String SelProductiveVisitHeader = "KPIRoute/SelProductiveVisitHeader";
    public static final String SelProductiveVisitHeaderTag = "SelProductiveVisitHeader";
    public static final String[] SelProductiveVisitHeaderKeys = new String[]{
            "rotID",
            "UserID",
            "udpId",
            "date"
    };
    public static final String[] SelProductiveVisitHeaderJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "SeqNo",
            "CusVisitCount",
            "Status"
    };
    //Kpi - customer visit- nonproductive header

    public static final String SelNonProductiveVisitHeader = "KPIRoute/SelNonProductiveVisitHeader";
    public static final String SelNonProductiveVisitHeaderTag = "SelNonProductiveVisitHeader";
    public static final String[] SelNonProductiveVisitHeaderKeys = new String[]{
            "rotID",
            "UserID",
            "udpId",
            "date"
    };
    public static final String[] SelNonProductiveVisitHeaderJson = new String[]{
            "cus_ID",  //0
            "cus_code", //1
            "cus_name",
            "Arcus_name",
            "SeqNo",
            "CusVisitCount",
            "Status"
    };
    //Kpi - vtn transfer in header

    public static final String GetvtnTransferInHeader = "KPIService/GetTransferIn";
    public static final String GetvtnTransferInHeaderTag = "GetvtnTransferInHeader";
    public static final String[] GetvtnTransferInHeaderKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] GetvtnTransferInHeaderJson = new String[]{
            "ID",  //0
            "TransID", //1
            "RouteCode",
            "RouteName",
            "Status",
            "Date",
            "Time"
    };
    //Kpi - vtn transfer out header

    public static final String GetvtnTransferOutHeader = "KPIService/GetTransferOut";
    public static final String GetvtnTransferOutHeaderTag = "GetvtnTransferOutHeader";
    public static final String[] GetvtnTransferOutHeaderKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] GetvtnTransferOutHeaderJson = new String[]{
            "ID",  //0
            "TransID", //1
            "RouteCode",
            "RouteName",
            "Status",
            "Date",
            "Time"
    };
    //Kpi - vtn transfer detail

    public static final String GetTransferDetail = "KPIService/GetTransferDetail";
    public static final String GetTransferDetailTag = "GetTransferDetail";
    public static final String[] GetTransferDetailKeys = new String[]{
            "ID"
    };
    public static final String[] GetTransferDetailJson = new String[]{
            "Prd_Name",  //0
            "prd_Code", //1
            "turnouthuom",
            "turnoutluom",
            "turnouthqty",
            "turnoutlqty",
            "Confhqty",
            "conflqty",
            "udjhqty",
            "udjlqty",
            "CatId",
            "SubCatId",
            "prd_id",
            "TransferBatchDetail",
            "Prd_Spec",
            "prd_NameArabic"//15

    };
    public static final String[] VantoVanBatchDetailKpiJson = new String[]{
            "prd_Name",
            "prd_Code",
            "Number",
            "ExpiryDate",
            "BaseUOMID",
            "BaseUOMName",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "IsChecked",
            "ID",
            "prd_NameArabic"//11
    };
    //Kpi - Order request count

    public static final String SelOrderRequestCount = "KPIService/SelOrderCount";
    public static final String SelOrderRequestCountTag = "SelOrderRequest";
    public static final String[] SelOrderRequestCountKeys = new String[]{
            "udpId",
            "UserID",
            "rotID"
    };
    public static final String[] SelOrderRequestCountJson = new String[]{
            "SalesOrderCount",  //0
            "QuotationCount",
    };

//    OverrideOnline/InsOverrideOnlineApproval

    public static final String OverrideOnlineApprovalPHP = "OverrideOnline/InsOverrideOnlineApproval";
    public static final String OverrideOnlineApprovalTag = "OverrideOnline";
    public static final String[] OverrideOnlineApprovalKeys = new String[]{
            "cse_ID",
            "udp_ID",
            "rot_ID",
            "cus_ID",
            "Type",
            "ff1",
            "ff2",
            "ff3",
            "ff4",
            "ff5",
            "CompanyCode"
    };
    public static final String[] OverrideOnlineApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "TransID",


    };

    //    OverrideOnline/InsOverrideOnlineApproval
    public static final String OverrideOnlineApprovalSTATUSPHP = "OverrideOnline/GeStatusForOverrideApproval";
    public static final String OverrideOnlineApprovalSTATUSTag = "GetStatusForOverrideApproval";
    public static final String[] OverrideOnlineApprovalSTATUSKeys = new String[]{
            "TransID",
            "rotID"

    };
    public static final String[] OverrideOnlineApprovalSTATUSJson = new String[]{
            "Status",//(P- Pending, A-Approved, R-Rejected)
            "Type",
            "ID"

    };
    //    Insert for Secuirty deposit approval
    public static final String InsSecurityDepositApprovalPHP = "CouponApproval/InsSecurityDepositApproval";
    public static final String InsSecurityDepositApprovalTag = "InsSecurityDepositApproval";
    public static final String[] InsSecurityDepositApprovalKeys = new String[]{
            "cse_ID",
            "udp_ID",
            "rot_ID",
            "cus_ID",
            "CurrentDepo",
            "DepoTobeCollected",
            "CollectedCash",
            "ReasonID",
            "CompanyCode"

    };
    public static final String[] InsSecurityDepositApprovalJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "TransID"

    };
    //    StatusForSecurityDepositApproval
    public static final String StatusForSecurityDepositApprovalPHP = "CouponApproval/GeStatusForSecurityDepositApproval";
    public static final String StatusForSecurityDepositApprovalTag = "StatusForSecurityDepositApproval";
    public static final String[] StatusForSecurityDepositApprovalKeys = new String[]{
            "udpID",
            "rotID",
            "TransID"

    };
    public static final String[] StatusForSecurityDepositApprovalJson = new String[]{
            "Status"

    };
    //Recent Sales Cus
    public static final String RecentSalesCusPHP = "SelLastSales/SelectLastSales";
    public static final String RecentSalesCusTag = "RecentSalesTag";
    public static final String[] RecentSalesRequestCusKeys = new String[]{
            "rotID",
            "CusID"
            //  "datakey"
    };
    public static final String[] RecentSalesCusJson = new String[]{
            "sal_txn_ID",
            "sal_ID",
            "sal_cus_ID",
            "sld_itm_ID",
            "sld_HigherQty",
            "sld_HigherUOM",
            "sld_LowerQty",
            "sld_LowerUOM",
            "salesDate",
            "salesTime",
            "CreatedDate"
    };

    //Recent Orders
    public static final String RecentOrdersCusPHP = "SelLastSales/SelectLastOrder";
    public static final String RecentOrdersCusTag = "RecentOrdersTag";
    public static final String[] RecentOrdersRequestCusKeys = new String[]{
            "rotID",
            "CusID"
            //"datakey"
    };
    public static final String[] RecentOrdersCusJson = new String[]{
            "ord_ID",
            "OrderID",
            "odd_itm_ID",
            "odd_HigherQty",
            "odd_HigherUOM",
            "odd_LowerQty",
            "odd_LowerUOM",
            "ord_cus_ID",
            "orderDate",
            "orderTime",
            "CreatedDate"
    };
    //Planogram Header Data in AH
    public static final String GetPlanogramHeaderPHP = "PlanogramService/PlanogramHeader";
    public static final String GetPlanogramHeaderTag = "GetPlanogramHeader";
    public static final String[] GetPlanogramHeaderKeys = new String[]{
            "rot_ID",
            "cus_ID",
            "cse_ID"

    };
    public static final String[] GetPlanogramHeaderJson = new String[]{

            "plg_ID",
            "plg_Code",
            "plg_Name",//2
            "cus_Code",
            "cus_Name",//4
            "Date",
            "plg_ArName",//6
            "cus_ArName",//7
            "cus_ID",
            "plg_Image",
            "plt_Remarks",
            "plt_Image"


    };

    //Planogram Detail Data - not using
    public static final String GetPlanogramDetailDataPHP = "PlanogramService/PlanogramDetail";
    public static final String GetPlanogramDetailDataTag = "GetPlanogramDetailData";
    public static final String[] GetPlanogramDetailDataKeys = new String[]{
            "rot_ID",
            "plg_ID",
            "cus_ID"

    };
    public static final String[] GetPlanogramDetailDataJson = new String[]{
            "plg_ID",
            "plg_Code",
            "plg_Name",
            "plg_Image",
            "plt_Image",
            "plt_Remarks",
            "plg_ArName"//6

    };
    //AHCustomerFocList
    public static final String AHCustomerFOCListPHP = "ActionHistory/GetCustomerFOCActionHistory";
    public static final String AHCustomerFOCListTag = "AhCustomerFOC";
    public static final String[] AHCustomerFOCListKeys = new String[]{
            "RotId",
            "UdpId",
            "Cus_ID",
            "Cse_Id"

    };
    public static final String[] AHCustomerFOCListJson = new String[]{
            "HeaderId",
            "FromDate",
            "ToDate",
            "Commend",
            "CreatedDate",
            "cfh_cus_ID",
            "cus_Code",
            "cus_Name",
            "FOCListDetail",
            "cus_ArName"

//            {prdID,HUOM,HQty,LUOM,LQty,totalqty}
    };
    public static final String[] AHCustomerFOCPrdListJson = new String[]{
            "prdID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "totalqty"
    };

    public static final String InsCustomerFeedbackPHP = "CustomerFeedback/PostInsItemFeedback";
    public static final String InsCustomerFeedbackTag = "InsCustomerFeedback";
    public static final String[] InsCustomerFeedbackKeys = new String[]{
            "CusId",
            "UserID",
            "Name",
            "Number",
            "Type",
            "Remarks",
            "ImageType",
            "FeedbackNature",
            "prd_ID",
            "cfb_Unq_Number",
            "rot_ID",
            "cfb_udp_ID",
            "cfb_cse_ID",
            "CompanyCode"
    };
    public static final String[] InsCustomerFeedbackJson = new String[]{
            "Mode",
            "Status"

    };
    public static final String InsGeneralFeedbackPHP = "CustomerFeedback/PostInsGeneralFeedback";
    public static final String InsGeneralFeedbackTag = "PostInsGeneralFeedback";
    public static final String[] InsGeneralFeedbackKeys = new String[]{
            "CusId",
            "UserID",
            "Name",
            "Number",
            "Type",
            "Remarks",
            "ImageType",
            "FeedbackNature",
            "cfb_Unq_Number",
            "rot_ID",
            "cfb_udp_ID",
            "cfb_cse_ID",
            "CompanyCode"
    };
    public static final String[] InsGeneralFeedbackJson = new String[]{
            "Mode",
            "Status"

    };
    public static final String ListProductFeedbackPHP = "CustomerFeedback/ListProductFeedback";
    public static final String ListProductFeedbackTag = "InsCustomerFeedback";
    public static final String[] ListProductFeedbackKeys = new String[]{
            "CusID",
    };
    public static final String[] ListProductFeedbackJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "is_CEOItem",
            "cat_Name",
            "sct_Name",
            "brd_Name",
            "ProductType",
            "CatName",
            "SubcatName",
            "BrandName",
            "Arprd_Name",//11
            "ArProductType", //12
            "ArCatName", //13
            "ArSubcatName",  //14
            "ArBrandName"  //15

    };
    public static final String ListCusFeedbackPHP = "CustomerFeedback/ListCusFeedback";
    public static final String ListCusFeedbackTag = "ListCusFeedback";
    public static final String[] ListCusFeedbackKeys  = new String[]{
            "CusID"

    };
    public static final String[] ListCusFeedbackJson = new String[]{
            "cfb_ID",
            "cfb_Number",
            "cfb_FeedBack_Type",
            "CreatedDate",
            "NewMessage",
            "cfb_Salesperson_Name",
            "Arcfb_Salesperson_Name"  //6

    };
    public static final String ListfeedbackNaturePHP = "CustomerFeedback/ListfeedbackNature";
    public static final String ListfeedbackNatureTag = "ListCusFeedback";
    public static final String[] ListfeedbackNatureKeys  = new String[]{

    };
    public static final String[] ListfeedbackNatureJson = new String[]{
            "cfn_ID",
            "cfn_Code",
            "cfn_Name",
            "cfn_ArName"

    };
    public static final String SelFeedbackHeaderImagesPHP = "CustomerFeedback/SelFeedbackHeaderImages";
    public static final String SelFeedbackHeaderImagesTag = "SelFeedbackHeaderImages";
    public static final String[] SelFeedbackHeaderImagesKeys  = new String[]{
            "cfb_ID"
    };
    public static final String[] SelFeedbackHeaderImagesJson = new String[]{
            "cfb_FeedBack_Type",
            "Remark",
            "Images"

    };
    public static final String selFeedbackHeaderPHP = "CustomerFeedback/SelFeedbackHeader";
    public static final String selFeedbackHeaderTag = "SelFeedbackHeader";
    public static final String[] selFeedbackHeaderKeys  = new String[]{
            "cfb_ID"
    };
    public static final String[] selFeedbackHeaderJson = new String[]{
            "CreatedDate",
            "Status",
            "cfb_Salesperson_Number",
            "Nature_Of_Feedback",
            "cfb_Salesperson_Name",
            "cfd_prd_ID", //5
            "prd_Code",
            "prd_Name",
            "cat_Name",
            "brd_Name",
            "sct_Name", //10
            "Arprd_Name",  //11
            "ArCatName",  //12
            "ArSubcatName",  //13
            "ArBrandName"  //14
    };
    public static final String PostInsFeedbackMessagesPHP = "CustomerFeedback/PostInsFeedbackMessages";
    public static final String PostInsFeedbackMessagesTag = "PostInsFeedbackMessages";
    public static final String[] PostInsFeedbackMessagesKeys  = new String[]{
            "fdm_cfb_ID",
            "UserID",
            "Message",
            "ImageType"
    };
    public static final String[] PostInsFeedbackMessagesJson = new String[]{
            "Mode",
            "Status"

    };
    public static final String ListFeedbackMessagePHP = "CustomerFeedback/ListFeedbackMessage";
    public static final String ListFeedbackMessageTag = "ListFeedbackMessage";
    public static final String[] ListFeedbackMessageKeys  = new String[]{
            "fdm_cfb_ID",

    };
    public static final String[] ListFeedbackMessageJson = new String[]{
            "fdm_ID",
            "fdm_Message",
            "fdm_Attachments",
            "usr_Name",
            "CreatedDate",
            "Type",
            "Mode",
            "Arusr_Name"  //7

    };
    public static final String SelListfeedbackNaturePHP = "CustomerFeedback/ListfeedbackNature";
    public static final String SelListfeedbackNatureTag = "ListfeedbackNature";
    public static final String[] SelListfeedbackNatureKeys = new String[]{

    };
    public static final String[] SelListfeedbackNatureJson = new String[]{
            "cfn_ID",
            "cfn_Code",
            "cfn_Name"
    };
    public static final String ResovedFeedbackPHP = "CustomerFeedback/ResovedFeedback";
    public static final String ResovedFeedbackTag = "InsAssetRemovalReq";
    public static final String[] ResovedFeedbackKeys = new String[]{
            "cfb_ID",

    };

    public static final String[] ResovedFeedbackJson = new String[]{
            "Mode",
            "Status"
    };
    public static final String GetFeedbackHeaderPHP = "ActionHistory/GetFeedbackHeader";
    public static final String GetFeedbackHeaderTag = "GetActionHistoryCounts";
    public static final String[] GetFeedbackHeaderKeys = new String[]{
            "udp_ID",
            "RotID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] GetFeedbackHeaderJson = new String[]{
            "cfb_ID",
            "cfb_Number",
            "cfb_FeedBack_Type",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "Date",
            "cus_ArName",
            "cfb_ArFeedBack_Type"

    };
    // Itemwise sales on customer insight Last visit
    public static final String GetLastVisitSalesHeaderPHP = "ItemWiseCustomerInsights/LastVisitSalesHeader";
    public static final String GetLastVisitSalesHeaderTag = "GetLastVisitSalesHeader";
    public static final String[] GetLastVisitSalesHeaderKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID"

    };
    public static final String[] GetLastVisitSalesHeaderJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotQty",
            "TotInvoice",
            "Item_ArName"

    };

    public static final String GetLastVisitSalesDetailPHP = "ItemWiseCustomerInsights/LastVisitSalesDetail";
    public static final String GetLastVisitSalesDetailTag = "LastVisitSalesDetail";
    public static final String[] GetLastVisitSalesDetailKeys = new String[]{
            "Item_ID",
            "cus_ID",
            "inv_ID"

    };
    public static final String[] GetLastVisitSalesDetailJson = new String[]{
            "Invoice_ID",
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",//3
            "Area_ID",
            "Area_Name",//5
            "inv_Type",
            "sld_ReturnType",
            "GrandTotal",
            "TotQty",
            "HeigherUOM",
            "sld_HigherQty",
            "LowerUOM",
            "sld_LowerQty",
            "CreatedDate",
            "CreatedTime",
            "Cus_ArName",//16
            "Area_ArName"//17

    };
    // Itemwise sales on customer insight Last Month
    public static final String GetMnthTillDatenLastThirtyDaysHeaderPHP = "ItemWiseCustomerInsights/MnthTillDatenLastThirtyDaysHeader";
    public static final String GetMnthTillDatenLastThirtyDaysHeaderTag = "GetMnthTillDatenLastThirtyDaysHeader";
    public static final String[] GetMnthTillDatenLastThirtyDaysHeaderKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID",
            "FromDate",
            "ToDate"
    };
    public static final String[] GetMnthTillDatenLastThirtyDaysHeaderJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotInvoice",
            "TotQty",
            "Item_ArName"

    };

    public static final String GetMnthTillDatenLastThirtyDaysDetailPHP = "ItemWiseCustomerInsights/MnthTillDatenLastThirtyDaysDetail";
    public static final String GetMnthTillDatenLastThirtyDaysDetailTag = "MnthTillDatenLastThirtyDaysDetail";
    public static final String[] GetMnthTillDatenLastThirtyDaysDetailKeys = new String[]{
            "Item_ID",
            "cus_ID",
            "FromDate",
            "ToDate",
            "inv_ID"

    };
    public static final String[] GetMnthTillDatenLastThirtyDaysDetailJson = new String[]{
            "Invoice_ID",
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",//3
            "Area_ID",
            "Area_Name",//5
            "inv_Type",
            "sld_ReturnType",
            "GrandTotal",
            "TotQty",
            "HeigherUOM",
            "sld_HigherQty",
            "LowerUOM",
            "sld_LowerQty",
            "CreatedDate",
            "CreatedTime",
            "Cus_ArName",//16
            "Area_ArName"//17

    };

    // Itemwise sales on KPI
    public static final String GetKpiItemWisePHP = "KPIItemWise/KPIItemWise";
    public static final String GetKpiItemWiseTag = "KPIItemWise";
    public static final String[] GetKpiItemWiseKeys = new String[]{
            "sal_usr_ID",
            "Fromdate",
            "todate",
            "CusID"

    };
    public static final String[] GetKpiItemWiseJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "GrandTotal",
            "TotInvoice",
            "TotQty",
            "prd_ArName"

    };
    // Itemwise customers on KPI
    public static final String GetKPICustomerInvoicePHP = "KPIItemWise/KPICustomerInvoice";
    public static final String GetKPICustomerInvoiceTag = "KPICustomerInvoice";
    public static final String[] GetKPICustomerInvoiceKeys = new String[]{
            "sal_usr_ID",
            "prd_ID",
            "Fromdate",
            "todate",
            "CusID"

    };
    public static final String[] GetKPICustomerInvoiceJson = new String[]{
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "GrandTotal",
            "TotInvoice",
            "TotQty",
            "inv_Type",
            "are_Name",
            "sal_cus_ID",
            "inv_ID",
            "prd_ID",
            "cus_ArName", //11
            "are_ArName"

    };
    // Itemwise Invoices on KPI
    public static final String GetKPIInvoicePHP = "KPIItemWise/KPIInvoice";
    public static final String GetKPIInvoiceTag = "KPIInvoice";
    public static final String[] GetKPIInvoiceKeys = new String[]{
            "sal_usr_ID",
            "sal_cus_ID",
            "inv_ID",
            "Fromdate",
            "todate",
            "prd_ID"

    };
    public static final String[] GetKPIInvoiceJson = new String[]{
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "GrandTotal",
            "inv_InvoiceID",
            "TotQty",
            "inv_Type",
            "are_Name",
            "sld_HigherUOM",
            "sld_LowerUOM",
            "sld_HigherQty",
            "sld_LowerQty",
            "sld_ReturnType",
            "cus_ArName",
            "are_ArName"

    };
    // Itemwise All Invoices on KPI
    public static final String GetKPIAllInvoicePHP = "KPIItemWise/KPIAllInvoice";
    public static final String GetKPIAllInvoiceTag = "KPIAllInvoice";
    public static final String[] GetKPIAllInvoiceKeys = new String[]{
            "prd_ID",
            "Fromdate",
            "todate",
            "UserId"
    };
    public static final String[] GetKPIAllInvoiceJson = new String[]{
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "GrandTotal",
            "inv_InvoiceID",
            "TotQty",
            "inv_Type",
            "are_Name",
            "sld_HigherUOM",
            "sld_LowerUOM",
            "sld_HigherQty",
            "sld_LowerQty",
            "sld_ReturnType",
            "cus_ArName",//13
            "are_ArName"//14

    };

    public static final String InsRoutePrinterPHP = "RoutePrinter/InsRoutePrinter";
    public static final String InsRoutePrinterTag = "InsRoutePrinter";
    public static final String[] InsRoutePrinterKeys = new String[]{
            "RotID",
            "UserID",
            "MacID",
            "PttID",
            "PtrID"

    };
    public static final String[] InsRoutePrinterJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    public static final String SelectExpiryNotificationsPHP = "KPIService/SelectExpiryNotifications";
    public static final String SelectExpiryNotificationsTag = "SelectExpiryNotifications";
    public static final String[] SelectExpiryNotificationsRequestKeys = new String[]{
            "RotID",
            "Type",
            "Range",
            "cusID"
    };
    public static final String[] SelectExpiryNotificationsJson = new String[]{
            "RotCode",//0
            "RotName",//1
            "CusCode",//2
            "CusName",//3
            "StartDate",//4
            "EndDate",//5
            "Name",//6
            "PrdName",//7
            "PrdCode",//8
            "ComName",//9
            "ComCode",//10
            "CusID"//11
    };

    public static final String UploadLargeVideoFileChunkPHP = "VideoUpload/UploadLargeFileChunk";
    public static final String UploadLargeVideoFileChunkTag = "UploadLargeFileChunk";
    public static final String[] UploadLargeVideoFileChunkRequestKeys = new String[]{
            "FileID",
            "ChunkOrder",
            "FileName",
            "FileChunk",
            "UserId",
            "TotalChunks",
            "Type",
            "CompanyCode"
    };
    public static final String[] UploadLargeVideoFileChunkJson = new String[]{
            "Res",
            "Title",
            "ReturnId",
            "Descr"
    };
    /// LoadIn Detail web service
    public static final String LoadInDetailLDWebSerivcePHP = "LoadInBatch/SelectLoadInDetailLD";
    public static final String LoadInDetailLDWebSerivceTag = "LoadInDetailLDWebSerivce";
    public static final String[] LoadInDetailLDWebSerivceRequestKeys = new String[]{
            "lid_lih_ID",
            "rotID"
    };
    public static final String[] LoadInDetailLDWebSerivceJson = new String[]{
            "lid_prd_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "lid_ID",
            "EndStock_H_UOM",
            "lod_EndStock_H_Qty",
            "EndStock_L_UOM",
            "lod_EndStock_L_Qty",
            "Fresh_H_UOM",
            "lid_HigherQty",
            "Fresh_L_UOM",
            "lid_LowerQty",
            "Final_H_UOM",
            "Final_H_Qty",
            "Final_L_UOM",
            "Final_L_Qty",
            "Adj_H_UOM",
            "Adj_L_UOM",
            "lid_AdjHigherQty",
            "lid_AdjLowerQty",
            "LI_H_UOM",
            "LI_H_Qty",
            "LI_L_UOM",
            "LI_L_Qty",
            "prd_cat_ID",
            "prd_sct_ID",
            "BatchSerial",
            "prd_IsBatchItem"
    };
    public static final String[] SelBatchLDJson = new String[]{
            "Lid",
            "LIDetailID",
            "Batch",
            "ExpiryDate",
            "BaseUOM",
            "orderedQty",
            "AdjQty",
            "LIQty",
            "prdid",
            "BatchID"
    };
    public static final String SelectCustomerSettingsPHP = "CustomerSettings/SelectCustomerSettings";
    public static final String SelectCustomerSettingsTag = "SelectCustomerSettings";
    public static final String[] SelectCustomerSettingsRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] SelectCustomerSettingsJson = new String[]{

    };
    public static final String GetCustomerMapHeaderPHP = "CustomerSettings/GetCustomerMapHeader";
    public static final String GetCustomerMapHeaderTag = "GetCustomerMapHeader";
    public static final String[] GetCustomerMapHeaderRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetCustomerMapHeaderJson = new String[]{
            "Cus_ID",
            "Cpm_Pmg_ID"
    };
    public static final String GetCusMapDetailPHP = "CusInsideManualDownload/GetCusMapDetail";
    public static final String GetCusMapDetailTag = "GetCusMapDetail";
    public static final String[] GetCusMapDetailRequestKeys = new String[]{
            "rot_ID",
            "cusID"
    };
    public static final String[] GetCusMapDetailJson = new String[]{
            "cpm_pmg_ID",
            "pmd_prd_ID",
            "pmd_VATPerc",
            "pmd_CusItmCode",
            "pmd_IsMustSell"
    };
    public static final String GetCusSplPriceHeaderPHP = "CusInsideManualDownload/GetCusSplAssignments";
    public static final String GetCusSplPriceHeaderTag = "GetCusSplPriceHeader";
    public static final String[] GetCusSplPriceHeaderRequestKeys = new String[]{
            "rot_ID",
            "cusID"
    };
    public static final String[] GetCusSplPriceHeaderJson = new String[]{
            "rcs_cus_ID",
            "prhID",
            "prh_PayMode",
            "prh_Code",
            "prh_Name",
            "crp_StartDate",
            "crp_EndDate,SDate"
    };
    public static final String GetCusSplPriceDetailPHP = "CusInsideManualDownload/GetCustomerSplDetail";
    public static final String GetCusSplPriceDetailTag = "GetCusSplPriceDetail";
    public static final String[] GetCusSplPriceDetailRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetCusSplPriceDetailJson = new String[]{
            "crp_prh_ID",
            "prd_ID",
            "pld_uom_ID",
            "pld_Price",
            "pld_ReturnPrice",
            "pld_StartDate"
    };
    // customer profile - update customer - promotion
    public static final String GetCustomerPromotionsPHP = "CustomerSettings/GetCustomerPromotions";
    public static final String GetCustomerPromotionsTag = "GetCustomerPromotions";
    public static final String[] GetCustomerPromotionsRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] GetCustomerPromotionsJson = new String[]{
            "prm_ID",
            "rcp_Rot_ID",
            "rcp_Cus_ID",
            "prm_Number",
            "prm_Name",
            "prm_qlh_ID",
            "prm_ash_ID",
            "prm_prt_ID",
            "prm_RepeatRange",
            "rcp_FromDate",
            "rcp_EndDate",
            "prt_Value",
            "prm_ArabicName",
            "prm_ItemType",
            "prm_Eligibility",
            "prm_ApplicableOn"
    };
    // customer profile - update customer - promotion qualification
    public static final String GetCustomerPromoQualificationPHP = "CustomerSettings/SelectPromotionQualification";
    public static final String GetCustomerPromoQualificationTag = "GetCustomerPromoQualification";
    public static final String[] GetCustomerPromoQualificationKeys = new String[]{
            "RotID",
            "CusID",
            "ComCode"
    };
    public static final String[] GetCustomerPromoQualificationJson = new String[]{
            "qlh_ID",
            "qlh_Name",
            "qld_prd_ID",
            "qlh_ArabicName",
            "qlh_Number"
    };
    // customer profile - update customer - promotion assignment
    public static final String GetCustomerPromoAssignmentPHP = "CustomerSettings/SelectPromotionAssignment";
    public static final String GetCustomerPromoAssignmentTag = "GetCustomerPromoAssignment";
    public static final String[] GetCustomerPromoAssignmentKeys = new String[]{
            "RotID",
            "CusID",
            "ComCode"
    };
    public static final String[] GetCustomerPromoAssignmentJson = new String[]{
            "AshID",
            "Asd_ash_ID",
            "AshName",
            "AshNumber",
            "AshArabicName",
            "AsdListingOrder"
    };
    // customer profile - update customer - promotion range
    public static final String GetCustomerPromoRangePHP = "CustomerSettings/SelectPromotionRange";
    public static final String GetCustomerPromoRangeTag = "GetCustomerPromoRangeNew";
    public static final String[] GetCustomerPromoRangeKeys = new String[]{
            "RotID",
            "CusID",
            "ComCode"
    };
    public static final String[] GetCustomerPromoRangeJson = new String[]{
            "PrmID", //promotion id
            "PrmName",
            "PrmNumber",
            "MinValue",
            "MaxValue",
            "OfferValue",
            "PrrID"
    };
    //Expiry alert- item details - header
    public static final String GetSalesBatchExpiryNotifyPHP = "Invoice/SelectSalesBatchExpiryNotify";
    public static final String GetSalesBatchExpiryNotifyTag = "SelectSalesBatchExpiryNotify";
    public static final String[] GetSalesBatchExpiryNotifyKeys = new String[]{
            "Range",
            "CusID",
            "CompanyCode"
    };
    public static final String[] GetSalesBatchExpiryNotifyJson = new String[]{
            "BatchCount",
            "ItemCount",
            "ItemUOM",
            "ItemCode",
            "ItemId",
            "ItemName"

    };

    //Expiry alert - batch details
    public static final String GetBatchDetailsExpiryNotifyPHP = "Invoice/SelectSalesBatchDetExpiryNotify";
    public static final String GetBatchDetailsExpiryNotifyTag = "GetBatchDetailsExpiryNotify";
    public static final String[] GetBatchDetailsExpiryNotifyKeys = new String[]{
            "Range",
            "CusID",
            "ItemID"
    };
    public static final String[] GetBatchDetailsExpiryNotifyJson = new String[]{
            "ItemCode",
            "BatchNo",
            "BatchCount",
            "BatchUOM",
            "TotalQty",
            "ExpiryDate",
            "ExpiryDay",
            "InvoiceCount",
            "ItemId",
            "ItemName",
            "BatchQty"

    };
    //Expiry alert - invoice details
    public static final String GetInvoiceDetailsExpiryPHP = "Invoice/SelectSalesBatchDetInvoices";
    public static final String GetInvoiceDetailsExpiryTag = "GetInvoiceDetailsExpiry";
    public static final String[] GetInvoiceDetailsExpiryKeys = new String[]{
            "Range",
            "CusID",
            "ItemID",
            "BatchId"
    };
    public static final String[] GetInvoiceDetailsExpiryJson = new String[]{
            "InvoiceNumber",
            "InvoiceDate",
            "InvoiceTime",
            "InvoiceQty",
            "InvoiceUOM"

    };
    public static final String GetchecklistServicejobPhp= "Service/GetCheckList";
    public static final String GetchecklistServicejobTag = "GetCheckList";
    public static final String[] GetchecklistServicejobKeys = new String[]{
            "serviceJobId"
    };
    public static final String[] GetchecklistServicejobJson = new String[]{
            "checkListID",
            "checkListName",
            "checkListNameArabic"

    };
    public static final String GetServicejobToolListPhp= "Service/GetToolList";
    public static final String GetServicejobToolListTag = "GetToolList";
    public static final String[] GetServicejobToolListKeys = new String[]{
            "routeId"
    };
    public static final String[] GetServicejobToolListJson = new String[]{
            "AccID",
            "AccName",
            "AccCode",
            "AccArName",
            "Qty"


    };

    public static final String AHExpiryNotificationPhp= "ActionHistory/SelectSalesBatchExpiryNotification";
    public static final String AHExpiryNotificationTag = "SelectSalesBatchExpiryNotification";
    public static final String[] AHExpiryNotificationKeys = new String[]{
            "RotID",
            "Range",
            "CompanyCode"
    };
    public static final String[] AHExpiryNotificationJson = new String[]{
            "RouteCode",
            "RouteName",
            "ItemTotExpiryCount",//4
            "BatchCount",//6
            "ItemCount",
            "ItemUOM",//8
            "ItemCode",//9
            "ItemId",
            "ItemName",//11
            "prd_NameArabic"
    };
    public static final String AHSalesBatchDetExpiryNotificationPhp= "ActionHistory/SelectSalesBatchDetExpiryNotification";
    public static final String AHSalesBatchDetExpiryNotificationTag = "SelectSalesBatchDetExpiryNotification";
    public static final String[] AHSalesBatchDetExpiryNotificationKeys = new String[]{
            "RotID",
            "Range",
            "ItemID"
    };
    public static final String[] AHSalesBatchDetExpiryNotificationJson = new String[]{
            "ItemCode",
            "BatchNo",
            "BatchCount",
            "BatchUOM",
            "BatchQty",
            "ExpiryDate",
            "ExpiryDay",
            "InvoiceCount",
            "ItemId",
            "ItemName",
            "TotalQty"

    };
    public static final String AHSelectSalesBatchDetInvoicesPhp= "ActionHistory/SelectSalesBatchDetInvoicesInAH";
    public static final String AHSelectSalesBatchDetInvoicesTag = "SelectSalesBatchDetInvoicesInAH";
    public static final String[] AHSelectSalesBatchDetInvoicesKeys = new String[]{
            "RotID",
            "Range",
            "ItemId",
            "BatchId"
    };
    public static final String[] AHSelectSalesBatchDetInvoicesJson = new String[]{
            "InvoiceNumber",
            "InvoiceDate",
            "InvoiceTime",
            "InvoiceQty",
            "InvoiceUOM",
    };
    // Coupon Collection AH
    public static final String AHSelCouponCollectionHeaderPhp= "ActionHistory/SelCouponCollectionHeader";
    public static final String AHSelCouponCollectionHeaderTag = "SelCouponCollectionHeader";
    public static final String[] AHSelCouponCollectionHeaderKeys = new String[]{
            "rot_ID",
            "com_Code"
    };
    public static final String[] AHSelCouponCollectionHeaderJson = new String[]{
            "cph_ID",
            "cph_Number",
            "cph_rot_ID",
            "Date",
            "Time",
            "Status"
    };

    public static final String AHSelCouponCollectionDetailPhp= "ActionHistory/SelCouponCollectionDetail";
    public static final String AHSelCouponCollectionDetailTag = "SelCouponCollectionDetail";
    public static final String[] AHSelCouponCollectionDetailKeys = new String[]{
            "cph_ID",
            "userID"
    };
    public static final String[] AHSelCouponCollectionDetailJson = new String[]{

            "cpd_ID",
            "cpd_cph_ID",
            "cpd_cpm_ID",
            "cpm_Code",
            "cpm_Name",
            "cpd_HigherQty",
            "cpd_AdjHigherQty",
            "cpd_FinalHigherQty",
            "Status",
            "BookDetail", //{ cpb_ID, cpb_cph_ID, cpb_cpd_ID, cpb_BookNumber, Status, IsChecked, LeafDetail(json){ cbl_ID, cbl_cph_ID, cbl_cpd_ID, cbl_cpb_ID, cbl_LeafNumber, Status, IsCheckedLeaf } }
            "ItemDetail", //{ prd_ID, prd_Code, prd_Name, cpm_Price }
            "cpm_Price",
            "cpm_NoOfLeaf",
            "cpm_Image",
            "cpm_ArName"
    };
    public static final String[] GetAHCouponCollectionBookJson = new String[]{
            "cpb_ID",
            "cpb_cph_ID",
            "cpb_cpd_ID",
            "cpb_BookNumber",
            "Status",
            "IsChecked",
            "LeafDetail"
    };
    public static final String[] GetAHCouponCollectionBookLeafJson = new String[]{
            "cbl_ID",
            "cbl_cph_ID",
            "cbl_cpd_ID",
            "cbl_cpb_ID",
            "cbl_LeafNumber",
            "Status",
            "IsCheckedLeaf"
    };
    public static final String[] GetAHCouponCollectionItemJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "cpm_Price"
    };

    // Coupon Return in  AH
    public static final String AHSelCouponReturnHeaderPhp= "ActionHistory/SelCouponReturnHeader";
    public static final String AHSelCouponReturnHeaderTag = "SelCouponReturnHeader";
    public static final String[] AHSelCouponReturnHeaderKeys = new String[]{
            "rot_ID",
            "com_Code"
    };
    public static final String[] AHSelCouponReturnHeaderJson = new String[]{
            "crh_ID",
            "crh_Number",
            "crh_rot_ID",
            "Date",
            "Time",
            "Status"
    };
    // Issued coupon header php AH
    public static final String AHSelIssuedCouponHeader= "ActionHistory/SelCouponIssueHeader";
    public static final String AHSelIssuedCouponHeaderTag = "AHSelIssuedCouponHeader";
    public static final String[] AHSelIssuedCouponHeaderKeys = new String[]{
            "udp_ID",
            "com_Code",
            "cus_ID",
            "rot_ID",
            "cse_ID"
    };
    public static final String[] AHSelIssuedCouponHeaderJson = new String[]{
            "cih_ID",
            "cih_Number",
            "cih_cus_ID",
            "Date",
            "Time",
            "Status",
            "Image"
    };

    //Issued coupon detail php AH
    public static final String AHIssuedCouponDetailPhp= "ActionHistory/SelCouponIssueDetail";
    public static final String AHIssuedCouponDetailTag = "SelCouponCollectionDetail";
    public static final String[] AHIssuedCouponDetailKeys = new String[]{
            "cih_ID",
            "udp_ID"
    };
    public static final String[] AHIssuedCouponDetailJson = new String[]{
            "cid_cih_ID",
            "cpm_Code",
            "cpm_Name",
            "cpm_Price",
            "Qty",
            "BookDetail" ,//{cpb_BookNumber}
            "cpm_NoOfLeaf"
    };
    public static final String[] AHIssuedCouponBookDetailJson = new String[]{
            "cpb_BookNumber"
    };

    // Return Empty Bottles in  AH Loadout
    public static final String AHSelCouponLOEmptyBottlesPhp= "ActionHistory/SelCouponLOEmptyBottles";
    public static final String AHSelCouponLOEmptyBottlesTag = "SelCouponLOEmptyBottles";
    public static final String[] AHSelCouponLOEmptyBottlesKeys = new String[]{
            "udp_ID",
            "com_Code"
    };
    public static final String[] AHSelCouponLOEmptyBottlesJson = new String[]{
            "cle_TransID",
            "cle_usr_id",
            "cle_rot_ID",
            "Date",
            "Time"
    };

    public static final String AHSelCouponLOEmptyBottlesDetailPhp= "ActionHistory/SelCouponLOEmptyBottlesDetail";
    public static final String AHSelCouponLOEmptyBottlesDetailTag = "SelCouponLOEmptyBottlesDetail";
    public static final String[] AHSelCouponLOEmptyBottlesDetailKeys = new String[]{
            "cle_TransID"
    };
    public static final String[] AHSelCouponLOEmptyBottlesDetailJson = new String[]{
            "cle_Qty",
            "prd_Code",
            "prd_Name",
            "cle_OffloadQty",
            "cle_AdjQty"
    };

    // ActionHistory Out Of Stock Header
    public static final String GETAHOOSHEADERPHP = "ActionHistory/GetOutOfStockHeader";
    public static final String GETAHOOSHEADERTag = "GetOutOfStockHeader";
    public static final String[] GETAHOOSHEADERKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] GETAHOOSHEADERJson = new String[]{
            "cus_Code",
            "cus_ID",
            "cus_Name",
            "CreatedDate",
            "Time",
            "osh_ucp_id"


    };
    // ActionHistory Out Of Stock Brand
    public static final String GETAHOOSBRANDPHP = "ActionHistory/GetOutOfStockBrand";
    public static final String GETAHOOSBRANDTag = "GetOutOfStockBrand";
    public static final String[] GETAHOOSBRANDKeys = new String[]{
            "osh_ucp_id"
    };
    public static final String[] GETAHOOSBRANDJson = new String[]{
            "brd_Code",
            "brd_Name",
            "brd_ID",
            "brd_Img",
            "HeaderID"

    };

    // ActionHistory Out Of Stock Location Details
    public static final String GETAHOOSLOCATIONACESSPOINTPHP = "ActionHistory/GetOutOfStockLocationAccessPoints";
    public static final String GETAHOOSLOCATIONACESSPOINTTag = "GetOutOfStockLocationAccessPoints";
    public static final String[] GETAHOOSLOCATIONACESSPOINTKeys = new String[]{
            "HeaderID"
    };
    public static final String[] GETAHOOSLOCATIONACESSPOINTJson = new String[]{
            "LocationID",
            "LocationName",
            "Type",
            "InitialImage",
            "FinalImage",
            "InitialRemark",
            "FinalRemark",
            "IsInitial",
            "IsFinal",
            "IsItemCheck"
    };
    // ActionHistory Out Of Stock Items Details
    public static final String GETAHOOSLOCATIONITEMSPHP = "ActionHistory/GetOutOfStockItems";
    public static final String GETAHOOSLOCATIONITEMSTag = "GetOutOfStockItems";
    public static final String[] GETAHOOSLOCATIONITEMSKeys = new String[]{
            "HeaderID",
            "locationID"
    };
    public static final String[] GETAHOOSLOCATIONITEMSJson = new String[]{
            "prd_Code",
            "prd_Name",
            "prd_ID",
            "Status"
    };
    //Lmd phps

    //Route items UOM select PHP Constants
    public static final String SelectRouteItemUOMPHP = "PreDeliveryInvoice/SelRouteItemUOM";
    public static final String SelectRouteItemUOMTag = "SelRouteItemUOM";
    public static final String SelectRouteItemUOMAllTag = "SelRouteItemUOMAll";
    public static final String[] SelectRouteItemUOMRequestKeys = new String[]{
            "prd_ID"
    };
    public static final String[] SelectRouteItemUOMJson = new String[]{
            "prd_ID",
            "prd_uom_ID",
            "pru_Price",
            "pru_IsDefault",
            "pru_UPC",
            "pru_ReturnPrice"

    };

    ///Load In PostDeliveryInvoice List Php Constants
    public static final String LoadInPostDeliveryInvoiceListPHP = "PostDeliveryInvoice/SelDispatchHeaderDataPostDelInv";
    public static final String LoadInPostDeliveryInvoiceListTag = "LoadInPostDeliveryInvoiceList";
    public static final String[] LoadInPostDeliveryInvoiceListRequestKeys = new String[]{
            "rot_ID",
            "usr_ID"
    };
    public static final String[] LoadInPostDeliveryInvoiceListJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "PayType",
            "dsp_ord_ID"

    };
    //Load In PostDeliveryInvoiceDetail List Php Constants
    public static final String LoadInPostDeliveryInvoiceDetailPHP = "PreDeliveryInvoice/SelDispatchDetailBatchDataDelInv";
    public static final String LoadInPostDeliveryInvoiceDetailTag = "LoadInPostDeliveryInvoiceDetail";
    public static final String[] LoadInPostDeliveryInvoiceDetailRequestKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] LoadInPostDeliveryInvoiceDetailJson = new String[]{
            "prd_ID",//0
            "prd_Code",//1
            "prd_Name",//2
            "HUOM",//3
            "HQty",//4
            "LUOM",//5
            "LQty",//6
            "AdjHUOM",//7
            "AdjHQty",//8
            "AdjLUOM",//9
            "AdjLQty",//10
            "finalHUOM",//11
            "finalHQty",//12
            "finalLUOM",//13
            "finalLQty",//14
            "dsd_TotalQty",//15
            "dsd_ID",//16
            "dsd_dsp_ID",//17
            "prd_NameArabic",//18
            "prd_Spec",//19
            "catid",//20
            "subcatid",//21
            "EnableOrderHold",//22
            "EnableReturnHold",//23
            "EnableDeliveryHold",//24
            "vatpercent",//25
            "DispatchBatch",//26
            "prd_BaseUOM",//27
            "HigherPrice",//28
            "LowerPrice",//29
            "dsd_rsn_ID",//30
            "TransType",//31
            "dsd_DiscountPercentage",//32
            "prd_WeighingItem",//33
            "PromoFlag"
    };
    public static final String[] SelBatchLmdLoadinJson = new String[]{
            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"



    };

    //Load In PostDeliveryInvoiceDetail List Php Constants
    public static final String InsPostDeliveryInvoicePHP = "PostDeliveryInvoice/InsDeliveredPostDelInvoice";
    public static final String InsPostDeliveryInvoiceTag = "LoadInInsPostDeliveryInvoice";
    public static final String[] InsPostDeliveryInvoiceRequestKeys = new String[]{
            "dsp_ID",
            "DetailXML",
            "BatchXML",
            "rot_ID",
            "Status",
            "dsp_Remarks",
            "dsp_Signature",
            "udp_ID"


    };
    public static final String[] InsPostDeliveryInvoiceJson = new String[]{
            "Descr",
            "Res",
            "Title"

    };

    ///Load In PreDeliveryInvoice List Php Constants
    public static final String LoadInPreDeliveryInvoiceListPHP = "PreDeliveryInvoice/SelDispatchHeaderDataPreDelInv";
    public static final String LoadInPreDeliveryInvoiceListTag = "LoadInPreDeliveryInvoiceList";
    public static final String[] LoadInPreDeliveryInvoiceListRequestKeys = new String[]{
            "rot_ID",
            "usr_ID"
    };
    public static final String[] LoadInPreDeliveryInvoiceListJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "salesID",
            "salesNo",
            "invoiceID",
            "invoiceNo",
            "invoiceType",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "PayType",
            "dsp_ord_ID"
    };
    public static final String CustomerMasterPHP = "PreDeliveryInvoice/SelCustomers";
    public static final String CustomerMasterTag = "SelCustomers";
    public static final String CustomerMasterAllTag = "SelCustomersAll";
    public static final String[] CustomerMasterRequestKeys = new String[]{
            "JSONString",
            "usr_ID"
    };
    public static final String[] CustomerMasterJson = new String[]{
    };
    public static final String InsUpdateDeliveryStatusPHP = "PreDeliveryInvoice/UpdateDispatches";
    public static final String InsUpdateDeliveryStatusTag = "InsUpdateDeliveryStatus";
    public static final String[] InsUpdateDeliveryStatusRequestKeys = new String[]{
            "JSONString",
            "Status",
            "UserId",
            "udpID"
    };
    public static final String[] InsUpdateDeliveryStatusJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //Return LMD
    public static final String ReturnRequestsLMDPHP = "PostDeliveryInvoice/GetReturnRequests";
    public static final String ReturnRequestsLMDTag = "GetReturnRequest";
    public static final String[] ReturnRequestsLMDKeys = new String[]{
            "rot_ID",
            "UserId"
    };
    public static final String[] ReturnRequestsLMDJson = new String[]{
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "RequestDetail",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType",
            "sal_ID"
    };
    //Load In PostDeliveryInvoiceDetail List Php Constants
    public static final String LoadInPreDeliveryInvoiceMasterDataPHP = "PreDeliveryInvoice/SelDispatchDataPreDelInv";
    public static final String LoadInPreDeliveryInvoiceMasterDataTag = "DispatchDataPreDelInv";
    public static final String[] LoadInPreDeliveryInvoiceMasterDataRequestKeys = new String[]{
            "rot_ID",
            "usr_ID"
    };
    public static final String[] LoadInPreDeliveryInvoiceMasterDataJson = new String[]{

    };
    //Return LMD
    public static final String SelGetLoadOutCountPHP = "PreDeliveryInvoice/GetLoadCount";
    public static final String SelGetLoadOutCountTag = "GetReturnRequest";
    public static final String[] SelGetLoadOutCountRequestKeys = new String[]{
            "userID",
            "rotID"
    };
    public static final String[] SelGetLoadOutCountJson = new String[]{
            "NDCount",
            "NPCount",
            "PDCount",
            "FDCount",
            "RtnGRCount",
            "RtnBRCount"
    };
    //     RequestDetail{prd_ID,HUOM,HQty,LUOM,LQty,prd_Name,prd_LongDesc,prd_cat_id,prd_sub_ID,prd_brd_ID,prd_NameArabic,prd_LongDescArabic,prd_Image,InvoiceNumber,inv_ID,prd_code,rrd_ID,rrd_rrh_ID,prd_IsBatchItem,RequestBatch(inner json)-{rrb_ID,rrb_rrh_ID,rrb_rrd_ID,rrb_Number,rrb_ExpiryDate,rrb_BaseUOM,rrb_Qty,ind_inv_ID,slb_ID,slb_sal_ID},sld_ID,sld_sal_ID}
    public static final String SelNPPHP = "PreDeliveryInvoice/PreGetLoadOutNP";
    public static final String SelNPTag = "PreGetLoadOutNP";
    public static final String[] SelNPRequestKeys = new String[]{
            "userID",
            "rotID"
    };
    public static final String[] SelNPJson = new String[]{
            "DispatchNumber",
            "Date",//1
            "cus_Code",//2
            "cus_Name",//3
            "dsp_ID",//4
            "ord_ID",//5
            "ReadyToLoadOut",//6
            "cus_ID",//7
            "OrderID",//8
            "Status",//9
            "cus_ArName",//10
            "DeliveryType",//11
            "dsp_ord_ID"//12
    };
    //
    public static final String DeliveryApprovalStatusPHP = "PreDeliveryInvoice/SeApprovalStatus";
    public static final String DeliveryApprovalStatusTag = "DeliveryApprovalStatus";
    public static final String[] DeliveryApprovalStatusKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] DeliveryApprovalStatusJson = new String[]{
            "Status",
            "rsn_Code",
            "rsn_Name",
            "prd_Code",
            "prd_Name",
            "prd_ID",
            "HeaderId"
    };
    //lmd partial delivery approval
    public static final String PostPartialDeliveryPHP = "PreDeliveryInvoice/PartialDeliveryApproval";
    public static final String PostPartialDeliveryTag = "PostPartialDelivery";
    public static final String[] PostPartialDeliveryKeys = new String[]{
            "JSONString",
            "JsonBatch",
            "OrderId",
            "Status",
            "UserId",
            "FinalAmount",
            "CompanyCode",
            "dsp_ID"
    };
    public static final String[] PostPartialDeliveryJson = new String[]{
            "Mode",
            "Status"
    };
    ///Load Out Not Delivered  Home List Php Constants
    public static final String LoNotDeliveredListPHP = "PreDeliveryInvoice/GetLoadOutND";
    public static final String LoNotDeliveredListTag = "LoNotDeliveredList";
    public static final String[] LoNotDeliveredListRequestKeys = new String[]{
            "userID",
            "rotID"
    };
    public static final String[] LoNotDeliveredListJson = new String[]{
            "DispatchNumber",
            "Date",
            "cus_Code",
            "cus_Name",
            "dsp_ID",
            "ord_ID",
            "cus_NameArabic",
            "OrderID",
            "Status",
            "dsp_DeliveryType",
            "dsp_ord_ID",
            "ReadyToLoadOut",
            "cus_ID"

    };


    ///Load Out Rework/Damage/Wrong Delivery List Php Constants
    public static final String LoReworkListPHP = "PreDeliveryInvoice/GetPreLoadOutRTN";
    public static final String LoReworkListTag = "GetLoadOutRTN";
    public static final String[] LoReworkListRequestKeys = new String[]{
            "rotId",
            "Type"
    };
    public static final String[] LoReworkListJson = new String[]{
            "Date",
            "cus_Code",
            "cus_Name",
            "dsp_ID",
            "sal_ID",
            "rrh_RequestNumber",
            "Time",
            "DispatchNumber",
            "dsp_cus_ID",
            "ReadyToLoadOut",
            "rrh_ID",
           "cus_NameArabic"
    };
    ///Load Out Rework/Damage/Wrong Detail Php Constants
    public static final String LoReworkDetailPHP = "PreDeliveryInvoice/GetPreLORTNItemBatch";
    public static final String LoReworkDetailTag = "LoReworkDetailTag";
    public static final String[] LoReworkDetailRequestKeys = new String[]{
            "rrh_ID",
            "dsp_ID"
    };
    public static final String[] LoReworkDetailJson = new String[]{
            "rrd_ID",//0
            "Prd_ID",
            "Prd_Name",
            "Prd_Code",
            "Prd_Spec",
            "Prd_Description",
            "Prd_ItemLongDesc",//6
            "Prd_ArabicItemLongDesc",
            "prd_cat_ID",
            "prd_sct_ID",
            "prd_brd_ID",
            "prd_NameArabic",//11
            "Prd_isOrderHold",
            "Prd_isReturnHold",
            "Prd_isSalesHold",
            "Prd_ArabicDescription",
            "prd_Image",
            "prd_BaseUOM",
            "rrd_HUOM",//18
            "rrd_HQty",
            "rrd_LUOM",
            "rrd_LQty",
            "rrh_inv_ID",
            "rrd_HigherPrice",
            "rrd_LowerPrice",
            "rrd_LineTotal",
            "rrd_Vat",
            "rrd_GrandTotal",
            "ReasonCode",
            "rrd_ApprovedReason",//29
            "BatchSerial", //BatchSerialId ,  DetailId ,  Number ,  ExpiryDate ,  BaseUOM ,  Qty ,  prd_ID
            "sld_TransType",
            "prd_WeighingItem"
    };
    public static final String[] SelRetunBatchJson = new String[]{
            "BatchSerialId",
            "DetailId",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "Qty",
            "prd_ID"
    };

    ///Load Out Ins Rework Php Constants
    public static final String InsLoReworkPHP = "PreDeliveryInvoice/InsGetPreLoadOutRTN";
    public static final String InsLoReworkTag = "InsLoReworkTag";
    public static final String[] InsLoReworkRequestKeys = new String[]{
            "rrh_ID",
            "usr_ID",
            "udp_ID",
            "PV",
            "drv_ID",
            "XMLDatas", //"lod_prd_ID", "lod_HigherUOM", "lod_LowerUOM", "lod_HigherQty", "lod_LowerQty", "lod_FinalHigherQty", "lod_FinalLowerQty",
//             "lod_AdjHigherQty","lod_AdjLowerQty","lod_FinalHigherUOM","lod_FinalLowerUOM","lod_AdjHigherUOM","lod_AdjLowerUOM",
//             "lod_ExcessTotalQty","lod_rsn_ID","lod_LoadOutReason"
            "loh_Remarks",
            "loh_Signature",
            "ord_ID",
            "XMLBatchDatas", //"prdID", "lbs_Number", "lbs_ExpiryDate", "lbs_OrderedQty", "lbs_BaseUOM", "lbs_AdjustedQty", "lbs_LoadInQty"
            "ApprovedBy",
            "loh_ReturnType",
            "CompanyCode",
            "loh_cus_ID",
            "dsp_ID"

    };
    public static final String[] InsLoReworkJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// LoadOutDetail Php Constants
    public static final String LoadOutDetailNewPHP = "PreDeliveryInvoice/GetPreLoadOutItemBatch";
    public static final String LoadOutDetailNewTag = "LoadOutDetailNew";
    public static final String[] LoadOutDetailNewRequestKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] LoadOutDetailNewJson = new String[]{
            "Dsd_ID",//0
            "Prd_ID",//1
            "Prd_Name",//2
            "Prd_Code",//3
            "Prd_Spec",//4
            "Prd_Description",//5
            "Prd_ItemLongDesc",//6
            "Prd_ArabicItemLongDesc",//7
            "prd_cat_id",//8
            "prd_sct_ID",//9
            "prd_brd_ID",//10
            "prd_NameArabic",//11
            "Prd_isOrderHold",//12
            "Prd_isReturnHold",//13
            "Prd_isSalesHold",//14
            "Prd_ArabicDescription",//15
            "prd_Image",//16
            "prd_BaseUOM",//17
            "Dsd_HigherUOM",//18
            "Dsd_LowerUOM",//19
            "Dsd_HigherQty",//20
            "Dsd_LowerQty",//21
            "AdjHUOM",//22
            "AdjLUOM",//23
            "AdjHQty",//24
            "AdjLQty",//25
            "FinalHigherUOM",//26
            "FinalLowerUOM",//27
            "FinalHigherQty",//28
            "FinalLowerQty",//29
            "TransType",//30
            "VATPercent",//31
            "Price",//32
            "Discount",//33
            "BatchSerial",//34
            "dsd_rsn_ID",//35
            "rsn_Name",//36
            "Approval_rsnID",//37
            "Approval_rsnName",//38
            "prd_WeighingItem"//39
    };
    public static final String[] SelLoadOutBatchJson = new String[]{
            "DispBatSerialId",
            "DisDetailId",
            "prd_Code",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "prd_ID"
    };
    ///Load Out Ins Not Delivered Php Constants
    public static final String InsLoNotDeliveredPHP = "PreDeliveryInvoice/GetinsLoadND";
    public static final String InsLoNotDeliveredTag = "InsLoNotDeliveredTag";
    public static final String[] InsLoNotDeliveredRequestKeys = new String[]{
            "dsp_ID",
            "usr_ID",
            "udp_ID",
            "PV",
            "drv_ID",
            "XMLData",
            "loh_Remarks",
            "loh_Signature",
            "loh_ord_ID",
            "XMLBatchData",
            "ApprovedBy",
            "CompanyCode",
            "loh_cus_ID"
    };
    public static final String[] InsLoNotDeliveredJson = new String[]{
            "Title",
            "Res",
            "Descr"
    };

    //lmd Return Insertion
    public static final String InsReturnInvoicePostDelInvoicePHP = "PostDeliveryInvoice/InsSalesInvoicePostDelInvoice";
    public static final String InsReturnInvoicePostDelInvoiceTag = "InsReturnInvoicePostDelInvoiceTag";
    public static final String[] InsReturnInvoicePostDelInvoiceKeys = new String[]{

            "DetailXML",  //0
            "BatchXML",//1
            "sal_number",//2
            "sal_cus_ID",//3
            "sal_Remarks",//4
            "sal_rot_ID",//5
            "sal_usr_ID",//6
            "CreatedDate",//7
            "sal_SubTotal",//8
            "sal_VAT",//9
            "sal_Platform",//10
            "CreatedBy",//11
            "sal_cse_ID",//12
            "sal_udp_ID",//13
            "CreationMode",//14
            "GeoCode",//15
            "GeoCodeName",//16
            "sal_SalesAmount",//17
            "sal_InvoiceAmount",//18
            "sal_GoodRtnAmount",//19
            "sal_BadRtnAmount",//20
            "sal_FreeGoodAmount",//21
            "sal_Signature",//22
            "sal_ord_ID",//23
            "sal_RecieptImg",//24
            "VoidMode",//25
            "VoidTime",//26
            "sal_CreditAmntOverrideKey",//27
            "sal_CreditAmntOverridePass",//28
            "sal_CreditDayOverrideKey",//29
            "sal_CreditDayOverridePass",//30
            "sal_VoidOverrideKey",//31
            "sal_VoidOverridePass",//32
            "Void",//33
            "VoidUser",//34
            "VoidPlatform",//35
            "sal_FGSeperate",//36
            "sal_LPO_Number",//37
            "sal_CompanyCode",//38
            "DeliveryStatus",//39
            "rrh_ID",//40
            "AltInvNo",//41
            "sal_TotalPaidAmount",//42
            "inv_PayType",//43
            "inv_Discount",//44
            "inv_SubTotal_WO_Discount",//45
            "sal_ID",//46
            "DeliveryTime",//47
            "dsp_ID",//48
            "sal_InvoiceType"//49
//             "inv_GrandTotal"//50

    };
    public static final String[] InsReturnInvoicePostDelInvoiceJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "InvID"
    };
    // lmd - Delivery Insertion
    public static final String InsSalesInvoicePostDelInvoicePHP = "PostDeliveryInvoice/InsSalesInvoicePostDelInvoice";
    public static final String InsSalesInvoicePostDelInvoiceTag = "InsSalesInvoicePostDelInvoiceTag";
    public static final String[] InsSalesInvoicePostDelInvoiceKeys = new String[]{
            "sal_number",//0
            "DetailXML",  //1
            "BatchXML",//2
            "sal_cus_ID",//3
            "sal_Remarks",//4
            "sal_rot_ID",//5
            "sal_usr_ID",//6
            "CreatedDate",//7
            "sal_SubTotal",//8
            "sal_VAT",//9
            "sal_Platform",//10
            "CreatedBy",//11
            "sal_cse_ID",//12
            "sal_udp_ID",//13
            "CreationMode",//14
            "GeoCode",//15
            "GeoCodeName",//16
            "sal_SalesAmount",//17
            "sal_InvoiceAmount",//18
            "sal_GoodRtnAmount",//19
            "sal_BadRtnAmount",//20
            "sal_FreeGoodAmount",//21
            "sal_Signature",//22
            "sal_ord_ID",//23
            "sal_RecieptImg",//24
            "VoidMode",//25
            "VoidTime",//26
            "sal_CreditAmntOverrideKey",//26
            "sal_CreditAmntOverridePass",//28
            "sal_CreditDayOverrideKey",//29
            "sal_CreditDayOverridePass",//30
            "sal_VoidOverrideKey",//31
            "sal_VoidOverridePass",//32
            "Void",//33
            "VoidUser",//34
            "VoidPlatform",//35
            "sal_FGSeperate",//36
            "sal_LPO_Number",//37
            "sal_CompanyCode",//38
            "DeliveryStatus",//39
            "rrh_ID",//40
            "AltInvNo",//41
            "sal_TotalPaidAmount",//42
            "inv_PayType",//43
            "inv_Discount",//44
            "inv_SubTotal_WO_Discount",//45
            "sal_ID",//46
            "DeliveryTime",//47
            "dsp_ID",//48
            "sal_InvoiceType",//49
            "inv_GrandTotal",//50
            "sal_BaseCurrency",
            "sal_ConversionFactor",
            "sal_PaymentCurrency",
            "sal_PaidAmount",
            "DocType",
            "XMLApprovalID" //{dah_ID ,dct_ID , cso_ID}
    };
    public static final String[] InsSalesInvoicePostDelInvoiceJson = new String[]{
            "Res",
            "Title",
            "Descr",
            "InvID"
    };

    public static final String SelGetReturnItemBatchPHP = "LoadOut/GetReturnItemBatch";
    public static final String SelGetReturnItemBatchTag = "GetReturnItemBatch";
    public static final String[] SelGetReturnItemBatchRequestKeys = new String[]{
            "rtn_Id",
            "UserId"
    };
    public static final String[] SelGetReturnItemBatchJson = new String[]{
            "Id",//0
            "Name",//1
            "Code",//2
            "Spec",//3
            "Warehouse",//4
            "Rack",//5
            "Basket",//6
            "LocationId",//7
            "LocationName",//8
            "SysHUOM",//9
            "SysLUOM",//10
            "SysHQty",//11
            "SysLQty",//12
            "PromoType",//13
            "WeighingItem",//14
            "BatchSerial",//15
            "prd_Desc",//16
            "prd_LongDesc",//17
            "prd_cat_id",//18
            "prd_sub_ID",//19
            "prd_brd_ID",//20
            "prd_EnableOrderHold",//21
            "prd_EnableReturnHold",//22
            "prd_EnableDeliveryHold",//23
            "prd_NameArabic",//24
            "prd_DescArabic",//25
            "prd_Image",//26
            "prd_SortOrder",//27
            "brd_Code",//28
            "brd_Name",//29
            "prd_BaseUOM",//30
            "ApprovalReason",//31
            "ApprovalReasonID",//32
            "UserReason",//33
            "UserReasonID"//34

    };
    public static final String[] SelRetunBatch1Json = new String[]{
            "RtnBatSerialId",
            "RtnDetailId",
            "ItemCode",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "RtnQty"
    };


    ///Load In All PreDeliveryInvoice List Php Constants
    public static final String LoadInAllPreDeliveryInvoiceListPHP = "PreDeliveryInvoice/SelDispatchDataPreDelInvdata";
    public static final String LoadInAllPreDeliveryInvoiceListTag = "SelDispatchDataPreDelInvdata";
    public static final String[] LoadInAllPreDeliveryInvoiceListRequestKeys = new String[]{
            "rot_ID",
            "usr_ID"
    };
    public static final String[] LoadInAllPreDeliveryInvoiceListJson = new String[]{
            "ord_ID",//0
            "rot_ID",//1
            "rot_Code",//2
            "rot_Name",//3
            "cus_ID",//4
            "cus_Code",//5
            "cus_Name",//6
            "dispatchID",//7
            "dispatchNo",//8
            "salesID",//9
            "salesNo",//10
            "invoiceID",//11
            "invoiceNo",//12
            "invoiceType",//13
            "Date",//14
            "status",//15
            "modifiedDate",//16
            "cus_ArName",//17
            "Time",//18
            "PayType",//19
            "DispatchDetail",//20
            "dsp_ord_ID",//21




    };
    public static final String[] LoadInAllPreDeliveryDispatchListJson = new String[]{
            "prd_ID",//0
            "prd_Code",
            "prd_Name",
            "HUOM",
            "HQty",
            "LUOM",//5
            "LQty",
            "AdjHUOM",
            "AdjHQty",
            "AdjLUOM",
            "AdjLQty",//10
            "finalHUOM",
            "finalHQty",
            "finalLUOM",
            "finalLQty",
            "dsd_TotalQty",//15
            "dsd_ID",
            "dsd_dsp_ID",
            "prd_NameArabic",
            "prd_Spec",//19
            "catid",
            "subcatid",
            "EnableOrderHold",
            "EnableReturnHold",
            "EnableDeliveryHold",
            "vatpercent",//25
            "pru_Price",
            "prd_BaseUOM",
            "DispatchBatch",//28
            "HigherPrice",//29
            "LowerPrice",//30
            "dsd_DiscountPercentage",//31
            "TransType",//32
            "WeighingItem",//33
            "PromoFlag"//33
    };


    public static final String[] LoadInAllPreDeliveryDispatchBatchListJson = new String[]{

            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"

    };
    public static final String SelPDPHP = "PreDeliveryInvoice/GetLoadOutPD";
    public static final String SelPDTag = "GetLoadOutPD";
    public static final String[] SelPDRequestKeys = new String[]{
            "userID",
            "rotID"
    };
    public static final String[] SelPDJson = new String[]{
            "DispatchNumber",
            "Date",
            "cus_Code",
            "cus_Name",
            "dsp_ord_ID",
            "ord_ID",
            "cus_ID",
            "ReadyToLoadOut",
            "dsp_DeliveryType",
            "OrderID",
            "cus_NameArabic",
            "dsp_ID"
    };

    ///Load Out Ins Partially Delivered Php Constants
    public static final String InsLoPartDeliveredPHP = "PreDeliveryInvoice/GetinsLoadPD";
    public static final String InsLoPartDeliveredTag = "InsLoPartDeliveredTag";
    public static final String[] InsLoPartDeliveredRequestKeys = new String[]{
            "dsp_ID",
            "usr_ID",
            "udp_ID",
            "PV",
            "drv_ID",
            "XMLData",
            "loh_Remarks",
            "loh_Signature",
            "loh_ord_ID",
            "XMLBatchData",
            "ApprovedBy",
            "CompanyCode",
            "loh_cus_ID"
    };
    public static final String[] InsLoPotDeliveredJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// UpdateDeliveryStatusForPreDel Php Constants
    public static final String UpdateDeliveryStatusForPreDelPHP = "PreDeliveryInvoice/UpdateDeliveryStatusForPreDel";
    public static final String UpdateDeliveryStatusForPreDelTag = "UpdateDeliveryStatusForPreDel";
    public static final String[] UpdateDeliveryStatusForPreDelRequestKeys = new String[]{
            "sal_ID",
            "sal_DelStatus",
            "sal_DelTime",
            "sal_BaseCurrency",
            "sal_ConversionFactor",
            "sal_PaymentCurrency",
            "sal_PaidAmount"
    };
    public static final String[] UpdateDeliveryStatusForPreDelJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };


    ///Load Out Ins Not Delivered Php Constants
    public static final String InsLoNotProcessedPHP = "PreDeliveryInvoice/InsGetLoadOutNP";
    public static final String InsLoNotProcessedTag = "InsLoNPTag";
    public static final String[] InsLoNotProcessedRequestKeys = new String[]{
            "dsp_ID",
            "usr_ID",
            "udp_ID",
            "PV",
            "drv_ID",
            "XMLData",// lod_prd_ID, lod_HigherUOM, lod_LowerUOM, lod_HigherQty, lod_LowerQty, lod_FinalHigherQty, lod_FinalLowerQty, lod_AdjHigherQty,lod_AdjLowerQty,lod_AdjHigherQty,lod_AdjLowerQty,lod_FinalHigherUOM,lod_FinalLowerUOM,lod_AdjHigherUOM,lod_AdjLowerUOM,lod_ExcessTotalQty,lod_rsn_ID,lod_LoadOutReason
            "loh_Remarks",
            "loh_Signature",
            "loh_ord_ID",
            "XMLBatchData",//[prdID, lbs_Number, lbs_ExpiryDate, lbs_OrderedQty, lbs_BaseUOM, lbs_AdjustedQty, lbs_LoadInQty]
            "ApprovedBy",
            "CompanyCode",
            "loh_cus_ID"



    };
    public static final String[] InsLoNotProcessedJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    /// LoadOutDetail Php Constants
    public static final String LoadOutDetailPDPHP = "PreDeliveryInvoice/GetPreLOPDItemBatch";
    public static final String LoadOutDetailPDTag = "LoadOutDetailPD";
    public static final String[] LoadOutDetailPDRequestKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] LoadOutDetailPDJson = new String[]{
            "Dsd_ID",//0
            "Prd_ID",//1
            "Prd_Name",//2
            "Prd_Code",//3
            "Prd_Spec",//4
            "Prd_Description",//5
            "Prd_ItemLongDesc",//6
            "Prd_ArabicItemLongDesc",//7
            "prd_cat_id",//8
            "prd_sct_ID",//9
            "prd_brd_ID",//10
            "prd_NameArabic",//11
            "Prd_isOrderHold",//12
            "Prd_isReturnHold",//13
            "Prd_isSalesHold",//14
            "Prd_ArabicDescription",//15
            "prd_Image",//16
            "prd_BaseUOM",//17
            "Dsd_HigherUOM",//18
            "Dsd_LowerUOM",//19
            "Dsd_HigherQty",//20
            "Dsd_LowerQty",//21
            "AdjHUOM",//22
            "AdjLUOM",//23
            "AdjHQty",//24
            "AdjLQty",//25
            "FinalHigherUOM",//26
            "FinalLowerUOM",//27
            "FinalHigherQty",//28
            "FinalLowerQty",//29
            "TransType",//30
            "VATPercent",//31
            "Price",//32
            "Discount",//33
            "BatchSerial",//34
            "dsd_rsn_ID",//35
            "rsn_Name",//36
            "Approval_rsnID",//37
            "Approval_rsnName",//38
            "prd_WeighingItem"//39
    };
    public static final String[] SelLoadOutPDBatchJson = new String[]{
            "DispBatSerialId",
            "DisDetailId",
            "prd_Code",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "OrderedQty",
            "AdjustedQty",
            "LoadInQty",
            "prd_ID"
    };
    //LMD Transaction
    public static final String GetLMDTransactionPHP = "PostDeliveryInvoice/GetLMDTransaction";
    public static final String GetLMDTransactionTag = "GetLMDTransaction";
    public static final String[] GetLMDTransactionKeys = new String[]{


    };
    public static final String[] GetLMDTransactionJson = new String[]{
            "trn_ID",
            "trn_Name",
            "trn_OrderSeq",
            "trn_Enable",
            "trn_AppIndex",
            "trn_ArName"
    };
    public static final String DeliveryHeaderApprovalStatusPHP = "PreDeliveryInvoice/GetDeliveryApprovalHeaderStatus";
    public static final String DeliveryHeaderApprovalStatusTag = "DeliveryHeaderApprovalStatus";
    public static final String[] DeliveryHeaderApprovalStatusKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] DeliveryHeaderApprovalStatusJson = new String[]{
            "ApprovalStatus"
    };
    public static final String InsLoadCareeForwaredPHP = "PreDeliveryInvoice/InsLoadOutCarryForward";
    public static final String InsLoadCareeForwaredTag = "InsLoadOutCarryForward";
    public static final String[] InsLoadCareeForwaredRequestKeys = new String[]{
            "date",
            "dsp_ID",
            "UserId",
            "ApprovedBy"

    };
    public static final String[] InsLoLoadCareeForwaredJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    //LMD AHReturn
    public static final String GetReturnRequestHeaderPHP = "LMDActionHistory/GetReturnRequestHeader";
    public static final String GetReturnRequestHeaderTag = "GetReturnRequestHeader";
    public static final String[] GetReturnRequestHeaderKeys = new String[]{
            "rot_ID",
            "cus_ID"

    };
    public static final String[] GetReturnRequestHeaderJson = new String[]{
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType",
            "sal_ID",
            "cus_Code",
            "cus_Name",
            "Return_ArType",
            "cus_ArName"

    };

    //LMD AHReturnDetail
    public static final String GetReturnRequestBatchDetailPHP = "LMDActionHistory/GetReturnRequestBatchDetail";
    public static final String GetReturnRequestBatchDetailTag = "GetReturnRequestBatchDetail";
    public static final String[] GetReturnRequestBatchDetailKeys = new String[]{
            "rrh_ID"

    };
    public static final String[] GetReturnRequestBatchDetailJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",
            "prd_LongDesc",
            "prd_cat_id",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "prd_LongDescArabic",
            "prd_Image",
            "InvoiceNumber",
            "inv_ID",
            "prd_code",
            "rrd_ID",
            "rrd_rrh_ID",
            "prd_IsBatchItem",
            "RequestBatch", //{rrb_ID ,rrb_rrh_ID ,rrb_rrd_ID,rrb_Number ,rrb_ExpiryDate ,rrb_BaseUOM ,rrb_Qty,ind_inv_ID ,slb_ID,slb_sal_ID }
            "sld_ID",
            "sld_sal_ID",
            "prd_BaseUOM",
            "ReturnHQty",
            "ReturnLQty"
    };
    public static final String[] SelAhReturnBatchJson = new String[]{
            "rrb_ID",
            "rrb_rrh_ID",
            "rrb_rrd_ID",
            "rrb_Number",
            "rrb_ExpiryDate",
            "rrb_BaseUOM",
            "rrb_Qty",
            "ind_inv_ID",
            "slb_ID",
            "slb_sal_ID",
    };

    //Lmd action history -loadout header
    public static final String GetLoadOutAHPHP = "LMDActionHistory/GetLoadOut";
    public static final String GetLoadOutAHTag = "GetLoadOut";
    public static final String[] GetLoadOutAHRequestKeys = new String[]{
            "rotId",
            "cus_ID"

    };
    public static final String[] GetLoadOutHeaderAHJson = new String[]{

            "Date",
            "loh_Number",
            "Time",
            "Status",
            "loh_dsp_ID",
            "loh_ID"
    };

    // AH - Loadout Detail web service
    public static final String GetLoadoutDetailBatchAHPHP = "LMDActionHistory/GetLoadoutDetailBatch";
    public static final String GetLoadoutDetailBatchAHTag = "GetLoadoutDetailBatch";
    public static final String[] GetLoadoutDetailBatchAHKeys = new String[]{
            "loh_ID"
    };
    public static final String[] GetLoadoutDetailBatchAHJson = new String[]{
            "lod_id",
            "Prd_ID",
            "Prd_Name",
            "Prd_Code",
            "Prd_Spec",
            "Prd_Description",
            "Prd_ItemLongDesc",
            "Prd_ArabicItemLongDesc",
            "prd_cat_ID",
            "prd_sct_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "Prd_ArabicDescription",
            "prd_BaseUOM",
            "lod_HigherUOM",
            "lod_HigherQty",
            "lod_LowerUOM",
            "lod_LowerQty",
            "lod_FinalHigherQty",
            "lod_FinalLowerQty",
            "lod_AdjHigherQty",
            "lod_AdjLowerQty",
            "lod_FinalHigherUOM",
            "lod_FinalLowerUOM",
            "lod_AdjHigherUOM",
            "lod_AdjLowerUOM",
            "lod_ExcessTotalQty",
            "ReasonCode",
            "ReasonName",
            "BatchSerial" //{lbs_ID ,DetailId ,Number ,ExpiryDate ,BaseUOM lbs_OrderedQty ,lbs_AdjustedQty,lbs_LoadInQty,prd_ID}

    };
    public static final String[] GetLoadoutBatchDetailAHJson = new String[]{

            "lbs_ID",
            "DetailId",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "lbs_OrderedQty",
            "lbs_AdjustedQty",
            "lbs_LoadInQty",
            "prd_ID"
    };
    //Lmd action history -loadin header
    public static final String SelLoadInHeaderAHPHP = "LMDActionHistory/SelectLoadin";
    public static final String SelLoadInHeaderAHTag = "SelLoadInHeaderAH";
    public static final String[] SelLoadInHeaderAHRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"

    };
    public static final String[] SelLoadInHeaderAHJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "Type",
            "PayType",
            "dsp_ord_ID"  //16
    };

    // AH - LoadIn Detail web service
    public static final String SelLoadInDetailAHPHP = "LMDActionHistory/SelectLoadinBatchDetail";
    public static final String SelLoadInDetailAHTag = "SelLoadInDetailAH";
    public static final String[] SelLoadInDetailAHKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] SelLoadInDetailAHJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "AdjHUOM",
            "AdjHQty",
            "AdjLUOM",
            "AdjLQty",
            "finalHUOM",
            "finalHQty",
            "finalLUOM",
            "finalLQty",
            "dsd_TotalQty",
            "dsd_ID",
            "dsd_dsp_ID",
            "prd_NameArabic",
            "prd_Spec",
            "catid",
            "subcatid",
            "EnableOrderHold",
            "EnableReturnHold",
            "EnableDeliveryHold",
            "vatpercent",
            "pru_Price",
            "DispatchBatch",
            "prd_BaseUOM",
            "TransType",
            "HigherPrice",
            "LowerPrice",
            "dsd_rsn_ID",
            "prd_WeighingItem"
    };
    public static final String[] SelLoadInDetailBatchAHJson = new String[]{
            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"
    };

    //AH -Delivery header

    public static final String SelAHDeliveryHeaderPHP = "LMDActionHistory/SelectDeliveryHeader";
    public static final String SelAHDeliveryHeaderTag = "SelAHDeliveryHeader";
    public static final String[] SelAHDeliveryHeaderRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] SelAHDeliveryHeaderJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "Type",
            "PayType",
            "dsp_ord_ID",
            "DocType"
    };

    //AH-Delivery detail
    public static final String SelAHDeliveryDetailPHP = "LMDActionHistory/SelectDeliverytBatchDetail";
    public static final String SelAHDeliveryDetailTag = "SelAHDeliveryDetail";
    public static final String[] SelAHDeliveryDetailKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] SelAHDeliveryDetailJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "AdjHUOM",
            "AdjHQty",
            "AdjLUOM",
            "AdjLQty",
            "finalHUOM",
            "finalHQty",
            "finalLUOM",
            "finalLQty",
            "dsd_TotalQty",
            "dsd_ID",
            "dsd_dsp_ID",
            "prd_NameArabic",
            "prd_Spec",
            "catid",
            "subcatid",
            "EnableOrderHold",
            "EnableReturnHold",
            "EnableDeliveryHold",
            "vatpercent",
            "pru_Price",
            "DispatchBatch",
            "prd_BaseUOM",
            "TransType",
            "HigherPrice",
            "LowerPrice",
            "dsd_rsn_ID",
            "prd_WeighingItem"
    };
    public static final String[] SelAHDeliveryDetailBatchJson = new String[]{
            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"
    };

    //Lmd action history -loadin header
    public static final String SelKpiLoadInHeader = "LMDKPIService/SelLoadin";
    public static final String SelKpiLoadInHeaderTag = "SelKpiLoadInHeader";
    public static final String[] SelKpiLoadInHeaderRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"

    };
    public static final String[] SelKpiLoadInHeaderJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "Type",
            "PayType",
            "dsp_ord_ID"  //16
    };

    // kpi - LoadIn Detail web service
    public static final String SelKpiLoadInDetail = "LMDKPIService/SelLoadinBatchDetail";
    public static final String SelKpiLoadInDetailTag = "SelKpiLoadInDetail";
    public static final String[] SelKpiLoadInDetailKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] SelKpiLoadInDetailJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "AdjHUOM",
            "AdjHQty",
            "AdjLUOM",
            "AdjLQty",
            "finalHUOM",
            "finalHQty",
            "finalLUOM",
            "finalLQty",
            "dsd_TotalQty",
            "dsd_ID",
            "dsd_dsp_ID",
            "prd_NameArabic",
            "prd_Spec",
            "catid",
            "subcatid",
            "EnableOrderHold",
            "EnableReturnHold",
            "EnableDeliveryHold",
            "vatpercent",
            "pru_Price",
            "DispatchBatch",
            "prd_BaseUOM",
            "TransType",
            "HigherPrice",
            "LowerPrice",
            "dsd_rsn_ID",
            "prd_WeighingItem"
    };
    public static final String[] SelKpiLoadInDetailBatchJson = new String[]{
            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"
    };

    //LMD KPIReturn
    public static final String GetReturnReqHeaderPHP = "LMDKPIService/GetReturnReqHeader";
    public static final String GetReturnReqHeaderTag = "GetReturnReqHeader";
    public static final String[] GetReturnReqHeaderKeys = new String[]{
            "rot_ID",
            "cus_ID"

    };
    public static final String[] GetReturnReqHeaderJson = new String[]{
            "InvoiceNumber",
            "RequestNumber",
            "date",
            "cus_ID",
            "Request_ID",
            "inv_ID",
            "ReturnType", //6
            "sal_ID",
            "cus_Code",
            "cus_Name",
            "Status",
            "cus_ArName"

    };

    //LMD KPIReturnDetail
    public static final String GetReturnRequestKPIDetailPHP = "LMDKPIService/GetReturnReqBatchDetail";
    public static final String GetReturnRequestKPIDetailTag = "GetReturnRequestBatchDetail";
    public static final String[] GetReturnRequestKPIDetailKeys = new String[]{
            "rrh_ID"

    };
    public static final String[] GetReturnRequestKPIDetailJson = new String[]{
            "prd_ID",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "prd_Name",
            "prd_LongDesc",
            "prd_cat_id",
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "prd_LongDescArabic",
            "prd_Image",
            "InvoiceNumber",
            "inv_ID",
            "prd_code",
            "rrd_ID",
            "rrd_rrh_ID",
            "prd_IsBatchItem",
            "RequestBatch", //{rrb_ID ,rrb_rrh_ID ,rrb_rrd_ID,rrb_Number ,rrb_ExpiryDate ,rrb_BaseUOM ,rrb_Qty,ind_inv_ID ,slb_ID,slb_sal_ID }
            "sld_ID",
            "sld_sal_ID",
            "prd_BaseUOM",
            "ReturnHQty",
            "ReturnLQty"
    };
    public static final String[] SelKPIReturnBatchJson = new String[]{
            "rrb_ID",
            "rrb_rrh_ID",
            "rrb_rrd_ID",
            "rrb_Number",
            "rrb_ExpiryDate",
            "rrb_BaseUOM",
            "rrb_Qty",
            "ind_inv_ID",
            "slb_ID",
            "slb_sal_ID",
    };
    //kpi -Delivery header

    public static final String SelKpiDeliveryHeaderPHP = "LMDKPIService/SelDeliveryHeader";
    public static final String SelKpiDeliveryHeaderTag = "SelAHDeliveryHeader";
    public static final String[] SelKpiDeliveryHeaderRequestKeys = new String[]{
            "rot_ID",
            "cus_ID"
    };
    public static final String[] SelKpiDeliveryHeaderJson = new String[]{
            "ord_ID",
            "rot_ID",
            "rot_Code",
            "rot_Name",
            "cus_ID",
            "cus_Code",
            "cus_Name",
            "dispatchID",
            "dispatchNo",
            "Date",
            "status",
            "modifiedDate",
            "cus_ArName",
            "Time",
            "Type",
            "PayType",
            "dsp_ord_ID",
            "DocType"
    };

    //AH-Delivery detail
    public static final String SelKpiDeliveryDetailPHP = "LMDKPIService/SelDeliverytBatchDetail";
    public static final String SelKpiDeliveryDetailTag = "SelAHDeliveryDetail";
    public static final String[] SelKpiDeliveryDetailKeys = new String[]{
            "dsp_ID"
    };
    public static final String[] SelKpiDeliveryDetailJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "AdjHUOM",
            "AdjHQty",
            "AdjLUOM",
            "AdjLQty",
            "finalHUOM",
            "finalHQty",
            "finalLUOM",
            "finalLQty",
            "dsd_TotalQty",
            "dsd_ID",
            "dsd_dsp_ID",
            "prd_NameArabic",
            "prd_Spec",
            "catid",
            "subcatid",
            "EnableOrderHold",
            "EnableReturnHold",
            "EnableDeliveryHold",
            "vatpercent",
            "pru_Price",
            "DispatchBatch",
            "prd_BaseUOM",
            "TransType",
            "HigherPrice",
            "LowerPrice",
            "dsd_rsn_ID",
            "prd_WeighingItem"
    };
    public static final String[] SelKpiDeliveryDetailBatchJson = new String[]{
            "dbs_ID",
            "dbs_dsp_ID",
            "dbs_dsd_ID",
            "dbs_Number",
            "dbs_ExpiryDate",
            "dbs_BaseUOM",
            "dbs_OrderedQty",
            "dbs_AdjustedQty",
            "dbs_LoadInQty"
    };

    //Lmd KPI -loadout header
    public static final String GetLoadOutHeaderPHP = "LMDKPIService/GetLoadOutHeader";
    public static final String GetLoadOutHeaderTag = "GetLoadOutHeader";
    public static final String[] GetLoadOutHeaderKeys = new String[]{
            "rotId",
            "cus_ID"

    };
    public static final String[] GetLoadOutHeaderJson = new String[]{

            "Date",
            "loh_Number",
            "Time",
            "Status",
            "loh_dsp_ID",
            "loh_ID",
            "CusID",
            "CusCode",
            "CusName",
            "CusArName"
    };

    // KPI - Loadout Detail web service
    public static final String GetLoadoutDetBatchPHP = "LMDKPIService/GetLoadoutDetBatch";
    public static final String GetLoadoutDetBatchTag = "GetLoadoutDetBatch";
    public static final String[] GetLoadoutDetBatchKeys = new String[]{
            "loh_ID"
    };
    public static final String[] GetLoadoutDetBatchJson = new String[]{
            "lod_id",
            "Prd_ID",
            "Prd_Name",
            "Prd_Code",
            "Prd_Spec",
            "Prd_Description",
            "Prd_ItemLongDesc",
            "Prd_ArabicItemLongDesc",
            "prd_cat_ID",
            "prd_sct_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "Prd_ArabicDescription",
            "prd_BaseUOM",
            "lod_HigherUOM",
            "lod_HigherQty",
            "lod_LowerUOM",
            "lod_LowerQty",
            "lod_FinalHigherQty",
            "lod_FinalLowerQty",
            "lod_AdjHigherQty",
            "lod_AdjLowerQty",
            "lod_FinalHigherUOM",
            "lod_FinalLowerUOM",
            "lod_AdjHigherUOM",
            "lod_AdjLowerUOM",
            "lod_ExcessTotalQty",
            "ReasonCode",
            "ReasonName",
            "BatchSerial" //{lbs_ID ,DetailId ,Number ,ExpiryDate ,BaseUOM lbs_OrderedQty ,lbs_AdjustedQty,lbs_LoadInQty,prd_ID}

    };
    public static final String[] GetLoadoutDetBatchKPIJson = new String[]{

            "lbs_ID",
            "DetailId",
            "Number",
            "ExpiryDate",
            "BaseUOM",
            "lbs_OrderedQty",
            "lbs_AdjustedQty",
            "lbs_LoadInQty",
            "prd_ID"
    };

    //Lmd KPI home page -loadout count
    public static final String KPIGetLoadCountPHP = "LMDKPIService/KPIGetLoadCount";
    public static final String KPIGetLoadCountTag = "KPIGetLoadCount";
    public static final String[] KPIGetLoadCountKeys = new String[]{
            "rotId"

    };
    public static final String[] KPIGetLoadCountJson = new String[]{
            "LO_NPCount",//0
            "NPCount",//1
            "LO_NDCount",//2
            "NDCount",//3
            "LO_PDCount",//4
            "PDCount",//5
            "LO_GRtnCount",//6
            "LO_BRtnCount",//7
            "GRtnCount",//8
            "BRtnCount",//9
            "NDCFCount",//10
            "NPCFCount"//11

    };
    //Lmd KPI home page -loadin count
    public static final String KPIGetLoadInCountPHP = "LMDKPIService/KPIGetLoadinCount";
    public static final String KPIGetLoadInCountTag = "KPIGetLoadinCount";
    public static final String[] KPIGetLoadInCountKeys = new String[]{
            "rotId"
    };
    public static final String[] KPIGetLoadInCountJson = new String[]{
            "LI_NPCount",
            "LI_PCount",
            "LI_RCount",
            "LI_CompltCount",
            "LI_TotCount"
    };
    //Lmd KPI home page -delivery count
    public static final String KPIGetDeliveryCountPHP = "LMDKPIService/KPIGetDeliveryCount";
    public static final String KPIGetDeliveryCountTag = "KPIGetDeliveryCount";
    public static final String[] KPIGetDeliveryCountKeys = new String[]{
            "rotId",
            "cusID"
    };
    public static final String[] KPIGetDeliveryCountJson = new String[]{
            "LO_NDCount",
            "LO_NPCount",
            "PDCount",
            "FDCount",
            "NPCount",
            "NDCount",
            "TotCount",
            "LOPDCount"//7
    };

    //Lmd KPI home page -scheduled return count
    public static final String KPIGetScheduledRtnCountPHP = "LMDKPIService/GetScheduledRtnCount";
    public static final String KPIGetScheduledRtnCountTag = "KPIGetScheduledRtnCount";
    public static final String[] KPIGetScheduledRtnCountKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] KPIGetScheduledRtnCountJson = new String[]{
            "ToalSchRtnWithInv",//0  withinv
            "SchRtnWithInvCompltd",//1 with inv completed
            "TotalSchRtnWithoutInv",//2 without inv
            "SchRtnWithoutInvCompltd",//3 without completed
            "TotalSchRtn",//4  //total
            "TotalSchRtnCompltd"//5  //total completed
    };
    // Return approval header status

    public static final String GetReturnApprovalHeaderStatusPHP = "PreDeliveryInvoice/GetReturnApprovalHeaderStatus";
    public static final String GetReturnApprovalHeaderStatusTag = "GetReturnApprovalHeaderStatus";
    public static final String[] GetReturnApprovalHeaderStatusKeys = new String[]{
            "rah_ID"

    };
    public static final String[] GetReturnApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus"
    };
    public static final String PreDeliveryReturnRequestApprovalPHP = "PreDeliveryInvoice/PostReturnRequestApprovals";
    public static final String PreDeliveryReturnRequestApprovalTag = "PreDeliveryReturnRequestApproval";
    public static final String[] PreDeliveryReturnRequestApprovalKeys = new String[]{

            "ReturnID" ,
            "UserId",
            "Status",
            "JSONString", // =>ItemId, HigherUOM ,HigherQty ,LowerUOM, LowerQty ,ReasonId
            "udpID",
            "rotID",
            "ReqID",// =>only for with invoices,other wise send 0
            "ReturnType",//=>GR/BR
            "ReturnMode", // =>WI/WOI  (with invoice/without invoice)
            "cus_ID",
            "JsonBatch",
            "CompanyCode",
            "cseID"

    };
    public static final String[] PreDeliveryReturnRequestApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransID"
    };
    //PreDeliveryInvoice/SelReturnApprovalStatus
    public static final String SelReturnApprovalHeaderPHP = "PreDeliveryInvoice/SelReturnApprovalStatus";
    public static final String SelReturnApprovalHeaderTag = "SelReturnApprovalHeader";
    public static final String[] SelReturnApprovalHeaderKeys = new String[]{
            "rah_ID"
    };
    public static final String[] SelReturnApprovalHeaderJson = new String[]{
            "Status",
            "rsn_Code",
            "rsn_Name",
            "prd_Code",
            "prd_Name",
            "prd_ID"
    };
    // AREA PHP Constants for DO
    public static final String SelectAreaPHP = "PreDeliveryInvoice/SelectArea";
    public static final String SelectAreaTag = "SelectArea";
    public static final String[] SelectAreaRequestKeys = new String[]{
            "rotID"
    };
    public static final String[] SelectAreaJson = new String[]{
            "are_ID",
            "are_Name",
            "are_NameArabic"
    };
    // Type PHP Constants for LMD
    public static final String SelectTypePHP = "PreDeliveryInvoice/SelectType";
    public static final String SelectTypeTag = "SelectType";
    public static final String[] SelectTypeRequestKeys = new String[]{
            "rotID"
    };
    public static final String[] SelectTypeJson = new String[]{
            "cls_ID",
            "cls_Name",
            "cls_NameArabic"
    };




    public static final String SelectLocPHP = "InstoreInventory/SelectCusLocations";
    public static final String SelectLocTag = "SelectCusLocations";
    public static final String[] SelectLocKeys = new String[]{
            "rotID",
            "cusID",
            "cseID"
    };
    public static final String[] SelectLocJson = new String[]{
            "LocID",
            "CusLocation",
            "Status",//1


    };
    public static final String SelectLocItemsPHP = "InstoreInventory/SelectCusInvoiceItemswithBatch";
    public static final String SelectLocItemsTag = "SelectCusLocations";
    public static final String[] SelectLocItemsKeys = new String[]{
            "rotID",
            "cusID",
            "cseID",
            "LocID"
    };
    public static final String[] SelectLocItemsJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "BatchCount",
            "BatchDetails"


    }; public static final String InsLocItemsPHP = "InstoreInventory/UpdateInstoreInventory";
    public static final String InsLocItemsTag = "UpdateInstoreInventory";
    public static final String[] InsLocItemsKeys = new String[]{
            "rotID",
            "cusID",
            "cseID",
            "CompanyCode",
            "JSONString"


    };
    public static final String[] InsLocItemsJson = new String[]{
            "Mode",
            "Status",
            "TransId"


    };
    public static final String[] SelectLocItemsBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "SoldQty",
            "AvailableQty"


    };
    public static final String AHSelCouponReturnDetailPhp= "ActionHistory/SelCouponReturnDetail";
    public static final String AHSelCouponReturnDetailTag = "SelCouponReturnDetail";
    public static final String[] AHSelCouponReturnDetailKeys = new String[]{
            "crh_ID",
            "userID"
    };
    public static final String[] AHSelCouponReturnDetailJson = new String[]{

            "crd_ID",//0
            "crd_crh_ID",
            "crd_cpm_ID",
            "cpm_Code",
            "cpm_Name",
            "crd_HigherQty",
            "crd_AdjHigherQty",
            "crd_FinalHigherQty",
            "crd_OffloadQty",
            "Status",
            "BookDetail", //10{crb_ID, crb_crh_ID, crb_crd_ID, crb_BookNumber, IsChecked}
            "cpm_Price",
            "cpm_NoOfLeaf",
            "cpm_Image",
            "cpm_ArName"
    };
    public static final String[] GetAHSelCouponReturnDetailBookJson = new String[]{
            "crb_ID",
            "crb_crh_ID",
            "crb_crd_ID",
            "crb_BookNumber",
            "IsChecked",

    };
    public static final String[] GetAHSelCouponReturnDetailBookLeafJson = new String[]{
            "cbl_ID",
            "cbl_cph_ID",
            "cbl_cpd_ID",
            "cbl_cpb_ID",
            "cbl_LeafNumber",
            "Status",
            "IsCheckedLeaf"
    };
    public static final String SelectSpecialPriceRequestPHP = "SpecialPriceReq/SelectSpecialPriceRequest";
    public static final String SelectSpecialPriceRequestTag = "SelectSpecialPriceRequest";
    public static final String[] SelectSpecialPriceRequestKeys = new String[]{
            "Rot_ID",
            "Cus_ID"
    };
    public static final String[] SelectSpecialPriceRequestJson = new String[]{
            "spr_ID",//0
            "spr_Name",//1
            "spr_fromDate",//2
            "spr_toDate",//3
            "CreatedDate",//4
            "Status",//5
            "Current_Level",
            "StatusArabic",
            "spr_NameArabic"

    };


    public static final String SelectSpecialPriceRequestDetailPHP = "SpecialPriceReq/SelectSpecialPriceDetails";
    public static final String SelectSpecialPriceRequestDetailTag = "SelectSpecialPriceRequest";
    public static final String[] SelectSpecialPriceRequestDetailKeys = new String[]{
            "spd_spr_ID"
    };
    public static final String[] SelectSpecialPriceRequestDetailJson = new String[]{
            "prd_Name",
            "prd_Code",
            "spd_HUOM",
            "spd_HPrice",
            "Status",
            "ChangedPrice",
            "prd_NameArabic",
            "StatusArabic"

    };

    public static final String InsSpecialPriceRequestPHP = "SpecialPriceReq/InsSpecialPriceRequest";
    public static final String InsSpecialPriceRequestTag = "InsSpecialPriceRequest";
    public static final String[] InsSpecialPriceRequestKeys = new String[]{
            "FromDate",
            "ToDate",
            "Cus_ID",
            "UserID",
            "cseID",
            "RotID",
            "PriceDetailXML", //"spd_prd_ID", "spd_UOM" , "spd_Price" , "spd_reason", "spd_remarks"}
            "CompanyCode"
    };
    public static final String[] InsSpecialPriceRequestJson = new String[]{
            "Res",
            "Title",
            "Descr"

    };
    public static final String KPISpecialPriceRequestHeaderPHP = "SpecialPriceReq/SelectSpecialPriceRequestActionHistory";
    public static final String KPISpecialPriceRequestHeaderTag = "SelectSpecialPriceRequestActionHistory";
    public static final String[] IKPISpecialPriceRequestHeaderKeys = new String[]{
            "Rot_ID",
            "Fdate",
            "EDate",
            "Cus_ID",
            "Mode"
    };
    public static final String[] KPISpecialPriceRequestHeaderJson = new String[]{
            "spr_ID",
            "spr_Name",
            "spr_fromDate",
            "spr_toDate",
            "CreatedDate",
            "Status",
            "Current_Level",
            "cus_code",
            "cus_name"

    };

    public static final String KPIFSPdIncentivePHP = "SpecialPriceReq/SelectSpecialPriceRequestIncentiveLevel";
    public static final String KPISPIncentiveTag = "SelectSpecialPriceRequestIncentiveLevel";
    public static final String[] KPISPIncentiveRequestKeys = new String[]{
            "rotID",
            "prdID",
            "spJson"
            /*"stdPrice",
            "splprice"
            "uom"*/
    };

    public static final String[] KPISPRequestJson = new String[]{
            "level",
            "MinPercentage",
            "maxPercentage",
            "IncentivePercentage",
            "PricePercentDiff"
    };
    // Coupon ReturnEmptyBottleHeader in AH
    public static final String AHSelCouponReturnEmptyBottleHeaderPhp= "ActionHistory/SelCouponReturnEmptyBottleHeader";
    public static final String AHSelCouponReturnEmptyBottleHeaderTag = "CouponReturnEmptyBottleHeader";
    public static final String[] AHSelCouponReturnEmptyBottleHeaderKeys = new String[]{
            "udp_ID",
            "cus_ID",
            "com_Code",
            "rot_ID",
            "cse_ID"
    };
    public static final String[] AHSelCouponReturnEmptyBottleHeaderJson = new String[]{
            "cre_TransactionId",
            "CreatedDate",
            "Time",
            "Void",
            "CusId"
    };
    // Coupon ReturnEmptyBottleHeader in AH
    public static final String AHSelCouponReturnEmptyBottleDetailPhp= "ActionHistory/SelCouponReturnEmptyBottleDetail";
    public static final String AHSelCouponReturnEmptyBottleDetailTag = "CouponReturnEmptyBottleDetail";
    public static final String[] AHSelCouponReturnEmptyBottleDetailKeys = new String[]{
            "cre_TransactionId"
    };
    public static final String[] AHSelCouponReturnEmptyBottleDetailJson = new String[]{
            "prd_ID",
            "cre_Qty",
            "prd_Code",
            "prd_Name"
    };

    //couponRedeemAH
    public static final String AHSelCouponRedeemedHeaderPhp= "ActionHistory/SelCouponRedeemedHeader";
    public static final String AHSelCouponRedeemedHeaderTag = "SelCouponRedeemedHeader";
    public static final String[] AHSelCouponRedeemedHeaderKeys = new String[]{
            "udp_ID",
            "rot_ID",
            "cus_ID",
            "cse_ID"
    };
    public static final String[] AHSelCouponRedeemedHeaderJson = new String[]{
            "InvoiceID",
            "CurrentSecurityDeposit",
            "CreatedDate",
            "LeafCount",
            "cpm_Name",
            "Void",
            "CusId"

    };
    //couponRedeemAHDetail
    public static final String AHSelCouponRedeemedDetailPhp = "ActionHistory/SelCouponRedeemedDetail";
    public static final String AHSelCouponRedeemedDetailTag = "SelCouponRedeemedHeader";

    // Optional: Keys for input parameters, if applicable
    public static final String[] AHSelCouponRedeemedDetailKeys = new String[]{
            "udp_ID",
            "rot_ID",
            "InvoiceID"
    };

    public static final String[] AHSelCouponRedeemedDetail_ItemKeys = new String[]{
            "ItemID",
            "ItemCode",
            "ItemName",
            "Qty",
            "UOM",
    };
    public static final String[] AHSelCouponRedeemedDetail_LeafKeys = new String[]{
            "BookID",
            "BookNumber",
            "LeafID",
            "LeafNumber"
    };
    public static final String[] AHSelCouponRedeemedDetail_BottleKeys = new String[]{
            "BottleID",
            "BottleName",
            "BottleQty",
            "BottleCode"
    };
    public static final String SelectFeedbackHeaderImagesPhp= "ActionHistory/SelectFeedbackHeaderImages";
    public static final String SelectFeedbackHeaderImagesTag = "SelectFeedbackHeaderImages";
    public static final String[] SelectFeedbackHeaderImagesKeys = new String[]{
            "cfb_ID"

    };
    public static final String[] SelectFeedbackHeaderImagesJson = new String[]{
            "cfb_FeedBack_Type",
            "Remark",
            "Images"

    };

    public static final String SelectFeedbackHeaderdetailPhp= "ActionHistory/SelectFeedbackHeader";
    public static final String SelectFeedbackHeaderdetailTag = "SelectFeedbackHeader";
    public static final String[] SelectFeedbackHeaderdetailKeys = new String[]{
            "cfb_ID"

    };
    public static final String[] SelectFeedbackHeaderdetailJson = new String[]{
            "CreatedDate",
            "Status",
            "cfb_Salesperson_Number",
            "Nature_Of_Feedback",
            "cfb_Salesperson_Name",
            "cfd_prd_ID",
            "prd_Code",
            "prd_Name",
            "cat_Name",
            "brd_Name",
            "sct_Name",
            "Arprd_Name",
            "ArCatName",
            "ArSubcatName",
            "ArBrandName"


    };
    public static final String SelectFeedbackMessagedetailPhp= "ActionHistory/SelectFeedbackMessage";
    public static final String SelectFeedbackMessagedetailTag = "SelectFeedbackMessage";
    public static final String[] SelectFeedbackMessagedetailKeys = new String[]{
            "cfb_ID"

    };
    public static final String[] SelectFeedbackMessagedetailJson = new String[]{
            "fdm_ID",
            "fdm_Message",
            "fdm_Attachments",
            "usr_Name",
            "CreatedDate",
            "Type",
            "Mode",
            "Arusr_Name"



    };
    //AH- item availability header
    public static final String AHSelItemAvailabilityHeaderPhp= "ActionHistory/SelItemAvailabilityHeader";
    public static final String AHSelItemAvailabilityHeaderTag = "AHSelItemAvailabilityHeader";
    public static final String[] AHSelItemAvailabilityHeaderKeys = new String[]{
            "dph_ID",  //udpID
            "cus_ID",
            "com_Code",
            "rot_ID",
            "ucp_ID"   //cseId

    };
    public static final String[] AHSelItemAvailabilityHeaderJson = new String[]{
            "iahID",
            "iahNumber",
            "cusCode",
            "cusName",
            "TransTime"
    };
    //AH- item availability detail
    public static final String AHSelItemAvailDetailPhp= "ActionHistory/SelItemAvailabilityDetail";
    public static final String AHSelItemAvailDetailTag = "AHSelItemAvailDetail";
    public static final String[] AHSelItemAvailDetailKeys = new String[]{
            "iah_ID"

    };
    public static final String[] AHSelItemAvailDetailJson = new String[]{
            "prdCode",
            "prdName",
            "prdDesc",
            "catCode",
            "catName",
            "Availability",
            "sctCode",
            "sctName",
            "Reason",
            "Remarks",
            "AvailableStock",
            "brdCode",
            "brdName",
            "prdNameArabic",
            "prdArabicItemLongDesc",
            "brdNameArabic",
            "sctNameArabic",
            "catNameArabic"
    };
    //    RevertRequest Status Approval
    public static final String RevertRequestApprovalPHP = "RevertUdp/InsRevertUdpRequest";
    public static final String RevertRequestApprovalTag = "RevertUdpRequest";
    public static final String[] RevertRequestApprovalKeys = new String[]{
            "JSONString" //(udpID, rotID, userID, CompanyCode,Type)

    };
    public static final String[] RevertRequestApprovalJson = new String[]{
            "Res",
            "Title",
            "TransID"

    };
    //    RevertRequest Status
    public static final String RevertStatusApprovalSTATUSPHP = "RevertUdp/SelectRevertUdpStatus";
    public static final String RevertStatusApprovalSTATUSTag = "RevertUdpStatus";
    public static final String[] RevertStatusApprovalSTATUSKeys = new String[]{
            "udpID",
            "rotID",
            "TransID"

    };
    public static final String[] RevertStatusApprovalSTATUSJson = new String[]{
            "Status" //(Pending,Approved,Rejected)

    };
    //RevertRequest Loadoutdetail
    public static final String RevertLODetailwithBatchPHP = "RevertUdp/SelectLODetailwithBatch";
    public static final String RevertLODetailwithBatchTag = "RevertLODetailwithBatch";
    public static final String[] RevertLODetailwithBatchKeys = new String[]{
            "udpID",
            "rotID",
            "userID"
    };
    public static final String[] RevertLODetailwithItemBatchJson = new String[]{
            "headerID",
            "userID",
            "udpID",
            "rotID",
            "detailID",
            "itemID",
            "HigherPrice",
            "LowerPrice",
            "CurrentStockHUOM",
            "CurrentStockLUOM",
            "CurrentStockHQty",
            "CurrentStockLQty",
            "OffloadHUOM",
            "OffloadLUOM",
            "OffloadHQty",
            "OffloadLQty",
            "AdjHUOM",
            "AdjLUOM",
            "AdjHQty",
            "AdjLQty",
            "BalanceHUOM",
            "BalanceLUOM",
            "BalanceHQty",
            "BalanceLQty",
            "EndStockHUOM",
            "EndStockLUOM",
            "EndStockHQty",
            "EndStockLQty",
            "ExcessTotalQty",
            "Prd_Spec",
            "Type",
            "BatchSerial",
            "prd_WeighingItem"
    };

    public static final String[] RevertLODetailwithBatchJson = new String[]{
            "BatchID",
            "batchCode",
            "headerID",
            "detailID",
            "batchQty",
            "productID",
            "batchCreatedDate",
            "batchDate",
            "BatchUOM"
    };
    //    RevertRequest Delete Loadout data
    public static final String RevertDelLodDetailwithBatchPHP = "RevertUdp/DelLodDetailwithBatch";
    public static final String RevertDelLodDetailwithBatchTag = "DelLodDetailwithBatch";
    public static final String[] RevertDelLodDetailwithBatchKeys = new String[]{
            "udpID",
            "rotID",
            "LoadOutBatchRevertJson" //(headerID,Type)

    };
    public static final String[] RevertDelLodDetailwithBatchJson = new String[]{
            "Res",
            "Title"

    };

    //oppurtunity creation customer type php
    public static final String SelOpportunityCustomerTypePHP = "Opportunity/SelectOpportunityCustomerType";
    public static final String SelOpportunityCustomerTypeTag = "SelOpportunityCustomerType";
    public static final String[] SelOpportunityCustomerTypeKeys = new String[]{

    };
    public static final String[] SelOpportunityCustomerTypeJson = new String[]{
            "opc_ID",
            "opc_Type"
    };

    //Expiry alert actual qty insertion
    public static final String InsActualQtyExpiryAlertPHP = "Invoice/InsActualQtySalesBatchSerial";
    public static final String InsActualQtyExpiryAlertTag = "InsActualQtyExpiryAlert";
    public static final String[] InsActualQtyExpiryAlertRequestsKeys = new String[]{
            "RotID",
            "BatchId",
            "ActualQty"
    };
    public static final String[] InsActualQtyExpiryAlertJson = new String[]{
            "Res",
            "Title"
    };
    //currency master php
    public static final String GetCurrencyMasterPhp= "Master/GetCurrencyMaster";
    public static final String GetCurrencyMasterTag = "GetCurrencyMaster";
    public static final String[] GetCurrencyMasterHeaderKeys = new String[]{
            "CompanyCode"
    };
    public static final String[] GetCurrencyMasterJson = new String[]{
            "currencyCode",
            "curencyName",
            "companyCode",
            "countryCode",
            "conversionValue",
            "decimalPlaces",
            "lowerDeno",
            "upperDeno",
            "image",
            "countryName",
            "companyName",
            "Status"

    };

    public static final String getCustomerActvityHeaderPHP = "ActionHistory/getCustomerActvityHeader";
    public static final String getCustomerActvityHeaderTag = "getCustomerActvityHeader";
    public static final String[] getCustomerActvityHeaderKeys = new String[]{
            "udp_ID",
            "rot_ID",
            "cus_ID",
            "cse_ID",

    };
    public static final String[] getCustomerActvityHeaderJson = new String[]{
            "cusCode",
            "cusName",
            "cah_Id",
            "cah_TransId",
            "cah_Code",
            "cah_Name",
            "cah_Description",
            "Status",
            "StartDate",
            "EndDate",
            "DetailCount",
            "CompletedCount"
    };
    public static final String getCustomerActvityDetailPHP = "ActionHistory/getCustomerActvityDetail";
    public static final String getCustomerActvityDetailTag = "getCustomerActvityHeader";
    public static final String[] getCustomerActvityDetailKeys = new String[]{
            "udp_ID",
            "cah_Id",
            "cse_Id"

    };
    public static final String[] getCustomerActvityDetailJson = new String[]{
            "cad_Id",
            "cad_Code",
            "cad_Name",
            "cad_Description",
            "cad_Type",
            "cad_DueDate",
            "cad_SortOrder",
            "cadStatus",
            "cad_ArabicName",
            "cad_TypeArabic",
            "cad_ArabicDescription"
    };
    public static final String getCustomerActvityDetailImagePHP = "ActionHistory/getCustomerActvityDetailImage";
    public static final String getCustomerActvityDetailImageTag = "getCustomerActvityHeader";
    public static final String[] getCustomerActvityDetailImageKeys = new String[]{
            "udp_ID",
            "cad_Id",

    };
    public static final String[] getCustomerActvityDetailImageJson = new String[]{
            "ReferenceImage",
            "AttachImages",
            "ImgStatus",
            "cad_Code",
            "cad_Name",
            "cad_Description",
            "cad_Remarks",
            "cad_Type",

    };
    public static final String GetSettlementHardCashDetailPhp = "RevertUdp/SettlementHardCashDetail";
    public static final String GetSettlementHardCashDetailTag = "SettlementHardCashDetail";
    public static final String[] GetSettlementHardCashDetailKeys = new String[]{
            "udpID",
            "companyCode"

    };
    public static final String[] GetSettlementHardCashDetailJson = new String[]{
            "CurrencyCode",
            "TotalAmount",
            "TotalAmtInBaseCurrency",
            "ConvertCurrency"

    };

    //coupon vanctock php in master data download

    public static final String SelCouponVanStockPHP = "VanstockBatch/GetAllCouponCollection";
    public static final String SelCouponVanStockTag = "SelCouponVanStock";
    public static final String[] SelCouponVanStockKeys = new String[]{
            "rot_ID"
    };
    public static final String[] SelCouponVanStockJson = new String[]{
            "cph_ID", //header id
            "cph_Number",
            "cph_rot_ID",
            "Date",
            "Time",
            "Status",
            "DetailList", //[(cpd_ID,cpd_cph_ID,cpd_cpm_ID,cpm_Code,cpm_Code,cpm_Name,cpd_HigherQty,cpd_AdjHigherQty,cpd_FinalHigherQty,Status, BookDetail[{(cpb_ID,cpb_cph_ID,cpb_cpd_ID,cpb_BookNumber,Status,IsChecked, LeafDetail[{{(cbl_ID,cbl_cph_ID,cbl_cpd_ID,cbl_cpb_ID,cbl_LeafNumber,Status,IsCheckedLeaf)}}], ItemDetail[(prd_ID,prd_Code,prd_Name,cpm_Price)},cpm_Price,cpm_NoOfLeaf,cpm_Image,cpm_ArName)}
            "cpm_Price",
            "cpm_NoOfLeaf",
            "cpm_Image",
            "cpm_ArName"
    };
    public static final String[] SelCouponVanStockDetailJson = new String[]{
            "cpd_ID",   // detail id
            "cpd_cph_ID", //header id
            "cpd_cpm_ID", //coupon id
            "cpm_Code",  //coupon code
            "cpm_Name",
            "cpd_HigherQty",
            "cpd_AdjHigherQty",
            "cpd_FinalHigherQty",
            "Status",
            "BookDetail", //[{(cpb_ID,cpb_cph_ID,cpb_cpd_ID,cpb_BookNumber,Status,IsChecked, LeafDetail[{{(cbl_ID,cbl_cph_ID,cbl_cpd_ID,cbl_cpb_ID,cbl_LeafNumber,Status,IsCheckedLeaf)}}],
            "ItemDetail" //[(prd_ID,prd_Code,prd_Name,cpm_Price)},)}
    };
    public static final String[] SelCouponVanStockBookDetailJson = new String[]{
            "cpb_ID",   //book id
            "cpb_cph_ID",  //header nid
            "cpb_cpd_ID",  //detail id
            "cpb_BookNumber",
            "Status",
            "IsChecked",
            "LeafDetail"  //[{{(cbl_ID,cbl_cph_ID,cbl_cpd_ID,cbl_cpb_ID,cbl_LeafNumber,Status,IsCheckedLeaf
    };
    public static final String[] SelCouponVanStockItemDetailJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "cpm_Price"
    };
    public static final String[] SelCouponVanStockLeafDetailJson = new String[]{
            "cbl_ID",  //leaf id
            "cbl_cph_ID", //header id
            "cbl_cpd_ID", //detail id
            "cbl_cpb_ID",  //book id
            "cbl_LeafNumber",
            "Status",
            "IsCheckedLeaf"
    };
    //Fieldservice
    public static final String GetFSRouteItemsPhp = "FieldService/GetFSChargesComponents";
    public static final String GetFSRouteItemsTag = "GetFSChargesComponents";
    public static final String[] GetFSRouteItemsKeys = new String[]{
            "Type"

    };
    public static final String[] GetFSRouteItemsDetailJson = new String[]{
            "fsc_ID",
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "fsc_Code",
            "fsc_Name",
            "fsc_VatPercentage",
            "status",
            "Arfsc_Name",
            "Arprd_Name"
    };

    public static final String InsVanStockApprovalRequestlPhp = "VanStockApproval/InsVanStockApprovalRequest";
    public static final String InsVanStockApprovalRequestTag = "SettlementHardCashDetail";
    public static final String[] InsVanStockApprovalRequestKeys = new String[]{
            "UserID",
            "rotId",
            "udpId",
            "CompanyCode",
            "DetailXML"    //:{"prd_ID","UOM","Qty","Type }
    };
    public static final String[] InsVanStockApprovalRequestJson = new String[]{
            "res",
            "des"

    };
    public static final String GetVSApprovalStatusPhp = "VanStockApproval/GetVSApprovalStatus";
    public static final String GetVSApprovalStatusTag = "GetVSApprovalStatus";
    public static final String[] GetVSApprovalStatusKeys = new String[]{
            "udpID",
            "vsa_ID"

    };
    public static final String[] GetVSApprovalStatusJson = new String[]{
            "Status"

    };
    public static final String GetVSApprovalCancelPhp = "VanStockApproval/GetVSApprovalCancel";
    public static final String GetVSApprovalCancelTag = "GetVSApprovalCancel";
    public static final String[] GetVSApprovalCancelKeys = new String[]{
            "udpID",
            "UserID",
            "vsa_ID"

    };
    public static final String[] GetVSApprovalCancelJson = new String[]{
            "res",
            "des"

    };
    public static final String GetSelVanstockBatchPhp = "VanStockApproval/SelVanstockBatch";
    public static final String GetSelVanstockBatchTag = "GetSelVanstockBatch";
    public static final String[] GetSelVanstockBatchKeys = new String[]{
            "udpID",
            "UserID"

    };
    public static final String[] GetSelVanstockBatchJson = new String[]{
            "vsn_ID",
            "vsn_udp_ID",
            "vsn_rot_ID",
            "vsn_prd_ID",
            "vsn_Qty",
            "vsn_Type",
            "prd_IsBatchItem",
            "VanstockBatch"

    };
    public static final String[] GetSelVanstockBatchDetailJson = new String[]{
            "vsb_ID" ,
            "vsb_Code",
            "vsb_vsn_ID",
            "vsb_Qty",
            "CreatedDate",
            "vsb_prd_ID",
            "vsb_Date",
            "BaseUOM"
    };
    // Multiple currency detail in KPI settlement
    public static final String GetSettlementMultiCurrencyDetailPhp = "KPIService/SelKPISettlementHardCashDetail";
    public static final String GetSettlementMultiCurrencyDetailTag = "SelKPISettlementHardCashDetail";
    public static final String[] GetSettlementMultiCurrencyDetailKeys = new String[]{
            "rotID"

    };
    public static final String[] GetSettlementMultiCurrencyDetailJson = new String[]{
            "PaymentCurrency",
            "TotalPaidAmount",
            "TotalExpectedAmount",
            "TotalVariance"

    };
    // SalesPromotionAssignmentItems
    public static final String SelectReturnItemsPHP = "ReturnItemBatch/SelectReturnItems";
    public static final String SelectReturnItemsTag = "SelectReturnItems";
    public static final String[] SelectReturnItemsRequestKeys = new String[]{
            "cusID",
            "rotID",
            "PaymentType"
    };
    public static final String[] SelectReturnItemsJson = new String[]{
            "Prd_Id",
            "Prd_Code",
            "Prd_Name",
            "Prd_NameArabic",
            "Prd_ItemLongDesc",
            "prd_Spec"
    };

    ///Load In Home List Php Constants
    public static final String AssetLoadInListPHP = "AssetAddRequest/GetAssetLoadIn";
    public static final String AssetLoadInListTag = "GetAssetLoadIn";
    public static final String[] AssetLoadInListRequestKeys = new String[]{
            "rotID",
            "companyCode",


    };
    public static final String[] AssetLoadInListJson = new String[]{
            "adh_ID",//0
            "aah_Name",
            "atm_Code",//2
            "atm_Name",
            "ast_Name",//4
            "ast_Code",
            "rot_Code",//6
            "cus_Code",
            "adh_DispatchDate",//8
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",//10
            "adh_LOStatus",
            "adh_VoidStatus",//12
            "CreatedBy",
            "CreatedDate",//14
            "Status",
            "adh_DispatchNo",//16
            "cus_Name",
            "aah_SerialNumber",
            "cus_NameArabic",//19
            "ast_ArName",

    };

    public static final String UpdateAssetLoadInCompleteStatusPHP = "AssetAddRequest/UpdateAssetLoadInComplete";
    public static final String UpdateAssetLoadInCompleteStatusTag = "UpdateAssetLoadInComplete";
    public static final String[] UpdateAssetLoadInCompleteStatusDataKeys = new String[]{
            "UserID",
            "UdpID",
            "rotId",
            "adh_DispatchNo",
            "CompanyCode",
            "Status"

    };
    public static final String[] UpdateAssetLoadInCompleteStatusJson = new String[]{
            "res",
            "des",
            "TransID"
    };

    public static final String UpdateAssetLoadInStatusPHP = "AssetAddRequest/UpdateAssetLoadInStatus";
    public static final String UpdateAssetLoadInStatusTag = "UpdateAssetLoadInComplete";
    public static final String[] UpdateAssetLoadInStatusDataKeys = new String[]{
            "ReasonID",
            "UserID",
            "UdpID",
            "rotId",
            "adh_DispatchNo",
            "CompanyCode",
            "Status"


    };
    public static final String[] UpdateAssetLoadInStatusJson = new String[]{
            "res",
            "des",
            "TransID"
    };


    public static final String GetRestrictedReturnInvoiceHeaderPhp = "Return/GetRestrictedReturnInvoiceHeader";
    public static final String GetRestrictedReturnInvoiceHeaderTag = "GetRestrictedReturnInvoiceHeader";
    public static final String[] GetRestrictedReturnInvoiceHeaderKeys = new String[]{
            "RotID",
            "UserID",
            "Type",
            "CusID",
            "ComCode"

    };
    public static final String[] GetRestrictedReturnInvoiceHeaderJson = new String[]{
            "InvoiceNumber",
            "date",
            "inv_ID"
//            "Total",
//            "Discount",
//            "SubTotal",
//            "VAT",
//            "GrandTotal"
    };
    public static final String GetRestrictedReturnInvoiceDetailPhp = "Return/GetRestrictedReturnInvoiceDetail";
    public static final String GetRestrictedReturnInvoiceDetailTag = "GetRestrictedReturnInvoiceDetail";
    public static final String[] GetRestrictedReturnInvoiceDetailKeys = new String[]{
            "inv_ID"

    };
    public static final String[] GetRestrictedReturnInvoiceDetailJson = new String[]{
            "prd_ID",
            "HUOM",
            "HUOM_ID",
            "HQty",
            "LUOM",
            "LUOM_ID",//5
            "LQty",
            "prd_Name",
            "prd_code",
            "prd_LongDesc",
            "prd_cat_id",//10
            "prd_sub_ID",
            "prd_brd_ID",
            "prd_NameArabic",
            "prd_LongDescArabic",
            "prd_Image",//15
            "HigherPrice",
            "LowerPrice",
            "VatPerc",
            "prd_IsBatchItem",
            "BatchSerial",//20
            "ind_TransType",
            "inv_payType",
            "spa_prm_ID",
            "prd_WeighingItem"

    };
    public static final String[] GetRestrictedReturnInvoiceDetailBatchJson = new String[]{
            "BatchNumber",
            "ExpiryDate",
            "BaseUOM",
            "BaseUOMID",
            "OrderedQty",
            "AdjustedQty",//5
            "LoadInQty",
            "ind_itm_ID",
            "inv_ID",
            "slb_ID",
            "slb_sld_ID",
            "slb_sal_ID"
    };


    //Pricechange in return
    public static final String GetPostReturnPriceUpdatePhp = "PriceUpdate/PostReturnPriceUpdate";
    public static final String GetPostReturnPriceUpdateTag = "PostReturnPriceUpdate";
    public static final String[] GetPostReturnPriceUpdateKeys = new String[]{
            "rotID",
            "cusID",
            "udpID",
            "usrID",
            "ReqID",
            "CompanyCode",
            "JSONString", //(ItemId,HigherUOM,HigherQty,stdHprice,chngdHprice,LowerUOM,LowerQty,stdLpricechngdLprice,ReasonId)
            "cseID"
    };
    public static final String[] GetPostReturnPriceUpdateJson = new String[]{
            "Mode",
            "Status",
            "TransId"

    };

    //Pricechange in return Status check
    public static final String  GetPriceChangeReturnUpdateApprovalHeaderStatusPhp = "PriceUpdate/GetPriceChangeReturnUpdateApprovalHeaderStatus";
    public static final String   GetPriceChangeReturnUpdateApprovalHeaderStatusTag = "GetPriceChangeReturnUpdateApprovalHeaderStatus";
    public static final String[]  GetPriceChangeReturnUpdateApprovalHeaderStatusKeys = new String[]{
            "rotID",
            "cusID",
            "ReqID"
    };
    public static final String[] GetPriceChangeReturnUpdateApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus",
            "HeaderID"

    };
    //Pricechange in Return Item Detail Status check
    public static final String GetpricechangeReturnDetailApprovalStatusPhp = "PriceUpdate/GetpricechangeReturnDetailApprovalStatus";
    public static final String GetpricechangeReturnDetailApprovalStatusTag = "GetpricechangeReturnDetailApprovalStatus";
    public static final String[] GetpricechangeReturnDetailApprovalStatusKeys = new String[]{
            "rotID",
            "cusID",
            "ReqID"
    };
    public static final String[] GetpricechangeReturnDetailApprovalStatusJson = new String[]{
            "prdid",//0
            "ApprovalStatus",//1
            "ApprovedHigherPrice",//2
            "ApprovedLowerPrice",//3
            "HigherUOM",//4
            "LowerUOM"//5

    };
    public static final String GetAssetInVanPhp = "AssetAddRequest/GetAssetInVan";
    public static final String GetAssetInVanTag = "GetAssetInVan";
    public static final String[] GetAssetInVanKeys = new String[]{
            "rotID",
            "companyCode"
    };
    public static final String[] GetAssetInVanJson = new String[]{
            "adh_ID",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "ast_Name",
            "ast_Code",//5
            "rot_Code",
            "cus_Code",
            "adh_DispatchDate",
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",//10
            "adh_LOStatus",
            "adh_VoidStatus",
            "CreatedBy",
            "CreatedDate",
            "Status",//15
            "adh_DispatchNo",
            "cus_Name",
            "aah_SerialNumber",
            "cus_NameArabic" ,//19
            "ast_ArName",//20
            "CFStatus",//21
            "CFDate"//22

    };
    public static final String GetAssetReturnDataPhp = "AssetLoadOut/GetAssetReturnData";
    public static final String GetAssetReturnDataTag = "GetAssetReturnData";
    public static final String[] GetAssetReturnDataKeys = new String[]{
            "arn_cus_ID",
            "arn_rot_ID"
    };
    public static final String[] GetAssetReturnDataVanJson = new String[]{
            "arn_ID",
            "arn_ast_ID",
            "ast_Code",
            "rot_Code",
            "cus_Code",//5
            "ast_Name",
            "arn_Type",
            "adh_DispatchNo",
            "adh_DispatchDate",
            "aah_Name",//10
            "atm_Code",
            "atm_Name",
            "arn_img",
            "arn_Remarks",
            "Status",//15
            "CreatedDate",
            "CreatedBy",
            "cus_Name",
            "aah_SerialNumber",
            "cus_NameArabic",//20
            "ast_ArName"
    };
    public static final String GetAssetToBeDeliveredPhp = "AssetAddRequest/GetAssetToBeDelivered";
    public static final String GetAssetToBeDeliveredTag = "GetAssetToBeDelivered";
    public static final String[] GetAssetToBeDeliveredKeys = new String[]{
            "rotID",
            "cusID",
            "companyCode"
    };
    public static final String[] GetAssetToBeDeliveredJson = new String[]{
            "adh_ID",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "ast_Name",
            "ast_Code",//5
            "rot_Code",
            "cus_Code",
            "adh_DispatchDate",
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",//
            "adh_LOStatus",
            "adh_VoidStatus",
            "CreatedBy",
            "CreatedDate",
            "Status",
            "adh_DispatchNo",
            "cus_Name",
            "ast_ID",
            "aah_SerialNumber",
            "ast_ArName",//20
            "aah_ArName"
    };
    public static final String UpdateDeliveryCompleteStatusPhp = "AssetAddRequest/UpdateDeliveryCompleteStatus";
    public static final String UpdateDeliveryCompleteStatusTag = "UpdateDeliveryCompleteStatus";
    public static final String[] UpdateDeliveryCompleteStatusKeys = new String[]{
            "rotID",
            "cusID",
            "companyCode",
            "DispatchNo",
            "AssetID",
            "UserID",
            "Remarks",
            "cseID"
    };
    public static final String[] UpdateDeliveryCompleteStatusJson = new String[]{
            "res",
            "des",
            "TransID"
    };
    public static final String GetAssetLoadInWithStatusPhp = "AssetAddRequest/GetAssetLoadInWithStatus";
    public static final String GetAssetLoadInWithStatusTag = "GetAssetLoadInWithStatus";
    public static final String[] GetAssetLoadInWithStatusKeys = new String[]{
            "companyCode",
            "rotID",
    };
    public static final String[] GetAssetLoadInWithStatusJson = new String[]{
            "adh_ID",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "ast_Name",
            "ast_Code",
            "rot_Code",
            "cus_Code",
            "adh_DispatchDate",
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",
            "adh_LOStatus",
            "adh_VoidStatus",
            "CreatedBy",
            "CreatedDate",
            "Status",
            "adh_DispatchNo",
            "cus_Name"
    };
    public static final String GetServiceApprovalDetailStatusPHP = "Service/GetServiceApprovalDetailStatus";
    public static final String GetServiceApprovalDetailStatusTag = "GetServiceApprovalDetailStatus";
    public static final String[] GetServiceApprovalDetailStatusKeys = new String[]{
            "ReqID",
            "usrID",
            "cusID",
            "udpID",
            "JobID"

    };
    public static final String[] GetServiceApprovalDetailStatusJson = new String[]{
            "Type",
            "HeaderID",
            "PrdID",
            "Status",
            "Reason"
    };
    //Price change approval in return request
    public static final String PostRetRequestPriceUpdateApprovalPhp = "PriceUpdate/PostRtnReqPriceUpdate";
    public static final String PostRetRequestPriceUpdateApprovalTag = "PostRetRequestPriceUpdateApproval";
    public static final String[] PostRetRequestPriceUpdateApprovalKeys = new String[]{
            "rotID",
            "cusID",
            "udpID",
            "usrID",
            "ReqID",
            "JSONString",//ItemId, HigherUOM, HigherQty, stdHprice, chngdHprice, LowerUOM, LowerQty, stdLprice, chngdLprice, ReasonId
            "CompanyCode",
            "cseID"
    };
    public static final String[] PostRetRequestPriceUpdateApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransId"

    };

    //Price change in return request - Status check
    public static final String  GetRetRequestPriceUpdateApprovalHeaderStatusPhp = "PriceUpdate/GetPriceChangeRtnReqApprHeaderStatus";
    public static final String   GetRetRequestPriceUpdateApprovalHeaderStatusTag = "GetRetRequestPriceUpdateApprovalHeaderStatus";
    public static final String[]  GetRetRequestPriceUpdateApprovalHeaderStatusKeys = new String[]{
            "rotID",
            "cusID",
            "ReqID"
    };
    public static final String[] GetRetRequestPriceUpdateApprovalHeaderStatusJson = new String[]{
            "ApprovalStatus"

    };

    //Price change in Return request Item Detail Status check
    public static final String GetpricechangeRetRequestApprovalDetailStatusPhp = "PriceUpdate/GetPricechangeRtnReqApprDetailStatus";
    public static final String GetpricechangeRetRequestApprovalDetailStatusTag = "GetpricechangeRetRequestApprovalDetailStatus";
    public static final String[] GetpricechangeRetRequestApprovalDetailStatusKeys = new String[]{
            "rotID",
            "cusID",
            "ReqID"
    };
    public static final String[] GetpricechangeRetRequestApprovalDetailStatusJson = new String[]{
            "prdid",
            "ApprovalStatus",
            "ApprovedHigherPrice",
            "ApprovedLowerPrice",
            "HigherUOM",
            "LowerUOM",
            "HeaderID"

    };

    ///Load In Home List Php Constants
    public static final String OpeningStockStatusPHP = "OpeningStock/GetConvertoOpeningstockStatus";
    public static final String OpeningStockStatusTag = "GetConvertoOpeningstockStatus";
    public static final String[] OpeningStockStatusKeys = new String[]{
            "loh_rot_ID",
            "loh_udp_ID"
    };
    public static final String[] OpeningStockStatusJson = new String[]{
            "OpeningStatus",
            "loh_ID"
    };

    ///Load In Home List Php Constants
    public static final String OpeningStockDetailPHP = "OpeningStock/InsConvertoopeningstock";
    public static final String OpeningStockDetailTag = "InsConvertoopeningstock";
    public static final String[] OpeningStockDetailKeys = new String[]{
            "loh_ID",
            "userid"
    };
    public static final String[] OpeningStockDetailJson = new String[]{
            "lih_TransID",
            "Time",
            "Date",
            "Status",
            "lih_ID",
            "Title",
            "Descr",
            "Res",
            "ReturnId",
            "details"
    };
    public static final String[] OpeningStockDetailItemJson = new String[]{
            "lid_prd_ID",
            "prd_Name",
            "prd_NameArabic",
            "prd_Code",
            "lid_ID",
            "EndStock_H_UOM",
            "lod_EndStock_H_Qty",
            "EndStock_L_UOM",
            "lod_EndStock_L_Qty",
            "Fresh_H_UOM",
            "lid_HigherQty",
            "Fresh_L_UOM",
            "lid_LowerQty",
            "Final_H_UOM",
            "Final_H_Qty",
            "Final_L_UOM",
            "Final_L_Qty",
            "Adj_H_UOM",
            "Adj_L_UOM",
            "lid_AdjHigherQty",
            "lid_AdjLowerQty",
            "LI_H_UOM",
            "LI_H_Qty",
            "LI_L_UOM",
            "LI_L_Qty",
            "prd_cat_ID",
            "prd_sct_ID",
            "BatchSerial",
            "prd_IsBatchItem",
            "prd_WeighingItem",
            "prd_HighUOM_UPC",
            "prd_LowUOM_UPC"
           // "prd_WeighingItem"
    };

    public static final String[] SelOpeningStockBatchJson = new String[]{
            "Lid",
            "LIDetailID",
            "Batch",
            "ExpiryDate",
            "BaseUOM",
            "orderedQty",
            "AdjQty",
            "LIQty",
            "prdid",
            "BatchID"
    };

    //Asset loadout selection
    public static final String GetAssetLoadOutDataPHP = "AssetLoadOut/GetLoadOutData";
    public static final String GetAssetLoadOutDataTag = "GetAssetLoadOutData";
    public static final String[] GetAssetLoadOutDataKeys = new String[]{
            "adh_rot_ID",
            "Status"
    };
    public static final String[] GetAssetLoadOutDataJson = new String[]{
            "adh_DispatchNo",
            "adh_ID",
            "adh_ast_ID",
            "cus_Name",
            "adh_udp_ID",
            "adh_rot_ID",
            "adh_DispatchDate",
            "adh_Remarks",
            "Status",
            "adh_cus_ID",
            "adh_Signature",
            "dsp_IsRotChanged",
            "adh_LOStatus",
            "cus_Code",
            "ast_Code",
            "ast_Name",
            "Type",
            "aah_SerialNumber",//17
            "atm_ID",//18
            "atm_SerialNo",
            "cus_NameArabic",//20
            "ast_ArName"

    };
    //Asset loadout selection
    public static final String InsLoadOutCarryForwardPHP = "AssetAddRequest/InsLoadOutCarryForward";
    public static final String InsLoadOutCarryForwardTag = "InsLoadOutCarryForward";
    public static final String[] InsLoadOutCarryForwardKeys = new String[]{
            "date",
            "adhID",
            "UserId",
            "ApprovedBy",
            "companyCode"

    };
    public static final String[] InsLoadOutCarryForwardJson = new String[]{
            "Res",
            "Title",
            "Descr"

    };
    //Asset loadout insertion
    public static final String InsAssetLoadOutDataPHP = "AssetLoadOut/InsAsstLoadoutData";
    public static final String InsAssetLoadOutDataTag = "InsAssetLoadOutData";
    public static final String[] InsAssetLoadOutDataKeys = new String[]{
            "alh_ast_ID",
            "usr_ID",
            "alh_udp_ID",
            "alh_rot_ID",
            "alh_Type",
            "alh_Remarks",
            "alh_ApprovedBy",
            "alh_ReturnType",
            "CreatedBy",
            "Status",
            "adh_DispatchNo"

    };
    public static final String[] InsAssetLoadOutDataJson = new String[]{
            "res",
            "Title",
            "Descr"
    };
    public static final String InsAsstLoadoutDataPHP = "AssetLoadOut/InsAsstLoadoutData";
    public static final String InsAsstLoadoutDataTag = "InsAsstLoadoutData";
    public static final String[] InsAsstLoadoutDatakeys = new String[]{
            "alh_ast_ID",
            "usr_ID",
            "alh_udp_ID",
            "alh_rot_ID",
            "alh_Type",
            "alh_Remarks",
            "alh_ReturnType",
            "adh_DispatchNo",
            "ApprovedBy",
            "adh_CompanyCode",
            "atm_ID",
            "atm_SerialNo",
            "adh_ID"
    };
    public static final String[] InsAsstLoadoutDataJson = new String[]{
            "res",
            "Title",
            "Descr"
    };

    public static final String UpdateAsstRtnDataPhp = "AssetLoadOut/UpdateAsstRtnData";
    public static final String UpdateAsstRtnDataTag = "UpdateAsstRtnData";
    public static final String[] UpdateAsstRtnDataKeys = new String[]{
            "arn_ID",
            "arn_rot_ID",
            "UserID",
            "arn_Remarks",
            "img",
            "arn_cus_ID"

    };
    public static final String[] UpdateAsstRtnDataJson = new String[]{
            "res",
            "des",
            "TransID"
    };
    public static final String PostReturnRequestBatchitemeditApprovalPHP = "Return/PostReturnRequestBatchitemeditApproval";
    public static final String PostReturnRequestBatchitemeditApprovalTag = "ReturnRequestBatchitemeditApproval";
    public static final String[] PostReturnRequestBatchitemeditApprovalKeys = new String[]{

            "ReturnID",
            "Type",
            "userID",
            "udpID",
            "rotID",
            "ReturnType",
            "cus_ID",
            "ReqID",
            "status",
            "JSONString"

    };
    public static final String[] PostReturnRequestBatchitemeditApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransID"
    };
    public static final String GetReturnBatchApprovalHeaderStatusPHP = "Return/GetReturnBatchApprovalHeaderStatus";
    public static final String GetReturnBatchApprovalHeaderStatusTag = "GetReturnApprovalHeaderStatus";
    public static final String[] GetReturnBatchApprovalHeaderStatusKeys = new String[]{
            "ReturnID",
            "userID"
    };
    public static final String[] GetReturnBatchApprovalHeaderStatusJson = new String[]{
            "ApprovalReason",
            "ApprovalStatus",
            "HeaderId"
    };

    public static final String GetReturnApprovalBatchStatusPHP = "Return/GetRetrunBatchApprovalStatus";
    public static final String GetReturnApprovalBatchStatusTag = "GetReturnBatchApprovalStatus";
    public static final String[] GetReturnApprovalBatchStatusKeys = new String[]{
            "ReturnID",
            "UserId"
    };
    public static final String[] GetReturnApprovalBatchStatusJson = new String[]{
            "ApprovalStatus",
            "Products",
            "ReasonID",
            "InvoiceID",
            "BatchNumber",
            "Type"
    };


//KPI Coupon Count
    public static final String SelCouponCollectionCountKPIPhp = "KPIService/SelCouponCollectionCount";
    public static final String SelCouponCollectionCountKPITag = "SelCouponCollectionCount";
    public static final String[] SelCouponCollectionCountKPIKeys = new String[]{
            "rotID",
            "udpId",
            "ComCode"

    };
    public static final String[] SelCouponCollectionCountKPIJson = new String[]{
            "CouponCount",
            "CollectedCount",
            "NotCollectedCount",
            "CouponSalesCount",
            "RmdCouponCount",
            "RtnBottleCount",
            "DepositCollected"
    };
    //KPI coupon Sales count
    public static final String SelKpiCouponIssuedCountPHP = "KPIService/SelCouponIssueCount";
    public static final String SelKpiCouponIssuedCountTag = "SelKpiCouponIssuedCount";
    public static final String[] SelKpiCouponIssuedCountKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode"
    };
    public static final String[] SelKpiCouponIssuedCountJson = new String[]{
            "CouponName",
            "TotalCollected",
            "Issued",
            "NotIssued",
            "Returned",
            "cpmID"
    };
    //KPI coupon Redeemed
    public static final String SelKpiCouponRedeemPHP = "KPIService/SelCouponRedeemed";
    public static final String SelKpiCouponRedeemTag = "SelKpiCouponRedeem";
    public static final String[] SelKpiCouponRedeemKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode"
    };
    public static final String[] SelKpiCouponRedeemJson = new String[]{
            "cpm_Name",
            "cbl_LeafNumber",
            "cpm_ArabicName"
    };
//KPI coupon collection header
    public static final String SelCouponCollectionHeaderPHP = "KPIService/SelCouponCollectionHeader";
    public static final String SelCouponCollectionHeaderTag = "SelCouponCollectionHeader";
    public static final String[] SelCouponCollectionHeaderKeys = new String[]{
            "rotID",
            "udpId",
            "ComCode"

    };
    public static final String[] SelCouponCollectionHeaderJson = new String[]{
            "TransID",
            "Date",
            "Status"
    };
    //KPI coupon collection detail
    public static final String SelCouponCollectionDetailPHP = "KPIService/SelCouponCollectionDetail";
    public static final String SelCouponCollectionDetailTag = "SelCouponCollectionDetail";
    public static final String[] SelCouponCollectionDetailKeys = new String[]{
            "TransID",
    };
    public static final String[] SelCouponCollectionDetailJson = new String[]{
            "cpmID",
            "cpmName",
            "HigherQty",
            "AdjHigherQty",
            "FinalHigherQty",
            "cpm_ArabicName"
    };
//KPI coupon collection Book detail
    public static final String SelCouponCollectionDetailDataPHP = "KPIService/SelCouponCollectionDetailData";
    public static final String SelCouponCollectionDetailDataTag = "SelCouponCollectionDetailData";
    public static final String[] SelCouponCollectionDetailDataKeys = new String[]{
           "cpmID",
            "TransID"
    };
    public static final String[] SelCouponCollectionDetailDataJson = new String[]{
            "BookNumber",
            "LeafletsCount",
            "IsChecked"
    };
    //KPI coupon detail -total collection data
    public static final String SelCouponDetailTotalCollectedPHP = "KPIService/SelTotalCollectedCouponByID";
    public static final String SelCouponDetailTotalCollectedTag = "SelCouponDetailTotalCollected";
    public static final String[] SelCouponDetailTotalCollectedKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode",
            "cpmID"
    };
    public static final String[] SelCouponDetailTotalCollectedJson = new String[]{
            "CouponName",
            "BookNumber",
            "cpm_ArabicName"
    };

    //KPI coupon detail -sold data
    public static final String SelCouponDetailIssuedPHP = "KPIService/SelIssuedCouponByID";
    public static final String SelCouponDetailIssuedTag = "SelCouponDetailIssued";
    public static final String[] SelCouponDetailIssuedKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode",
            "cpmID"
    };
    public static final String[] SelCouponDetailIssuedJson = new String[]{
            "CouponName",
            "BookNumber",
            "cpm_ArabicName"

    };

    //KPI coupon detail - not sold data
    public static final String SelCouponDetailNotIssuedPHP = "KPIService/SelNotIssuedCouponByID";
    public static final String SelCouponDetailNotIssuedTag = "SelCouponDetailNotIssued";
    public static final String[] SelCouponDetailNotIssuedKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode",
            "cpmID"

    };
    public static final String[] SelCouponDetailNotIssuedJson = new String[]{
            "CouponName",
            "BookNumber",
            "cpm_ArabicName"
    };
    //KPI coupon detail - returned data
    public static final String SelCouponDetailReturnedPHP = "KPIService/SelReturnedCouponByID";
    public static final String SelCouponDetailReturnedTag = "SelCouponDetailReturned";
    public static final String[] SelCouponDetailReturnedKeys = new String[]{
            "rotID",
            "udpID",
            "ComCode",
            "cpmID"
    };
    public static final String[] SelCouponDetailReturnedJson = new String[]{
            "CouponName",
            "BookNumber",
            "cpm_ArabicName"

    };
    //Action history newassetdelivery
    public static final String GetDeliveredAssetDetailsPHP = "AssetActionHistory/GetDeliveredAssetDetails";
    public static final String GetDeliveredAssetDetailsTag = "SelCouponDetailReturned";
    public static final String[] GetDeliveredAssetDetailsKeys = new String[]{
            "rotID",
            "udpID",
            "comCode",
            "cusID",
            "cseID"
    };
    public static final String[] GetDeliveredAssetDetailsJson = new String[]{
            "adh_ID",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "ast_Name",
            "ast_Code",
            "rot_Code",
            "cus_Code",
            "adh_DispatchDate",
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",
            "adh_LOStatus",
            "adh_VoidStatus",
            "CreatedBy",
            "CreatedDate",
            "Status",
            "adh_DispatchNo",
            "ast_ID",
            "Remarks",
            "AssetImage",
            "ast_ArabicName",
            "aah_ArabicName"
    };

    //AH Asset LoadIn
    public static final String SelAssetActionHistoryLoadInPHP = "AssetActionHistory/SelAssetActionHistoryLoadIn";
    public static final String SelAssetActionHistoryLoadInTag = "SelAssetActionHistoryLoadIn";
    public static final String[] SelAssetActionHistoryLoadInKeys = new String[]{
            "rotID",
            "companyCode"

    };
    public static final String[] SelAssetActionHistoryLoadInJson = new String[]{
            "adh_ID",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "ast_Name",
            "ast_Code",
            "rot_Code",
            "cus_Code",
            "adh_DispatchDate",
            "dsp_IsRotChanged",
            "adh_DeliveryStatus",
            "adh_LOStatus",
            "adh_VoidStatus",
            "CreatedBy",
            "CreatedDate",
            "Status",
            "adh_DispatchNo", //16
            "cus_Name",
            "Arast_Name",
            "Arcus_Name"
    };
    //AH Asset count
    public static final String SelAssetActionHistoryCountPHP = "AssetActionHistory/GetAssetCounts";
    public static final String SelAssetActionHistoryCountTag = "SelAssetActionHistoryCount";
    public static final String[] SelAssetActionHistoryCountKeys = new String[]{
            "rotID",
            "udpID",
            "comCode",
            "cusID",
            "cseID"
    };
    public static final String[] SelAssetActionHistoryCountJson = new String[]{
            "AssetAddRequestCount",
            "AssetRemoveRequestCount",
            "AssetTrackingCount",
            "DeliveredAssetCount",
            "AssetReturnCount"
    };
    //AH Asset Return
    public static final String SelAssetReturnDataInAHPHP = "AssetActionHistory/SelAssetReturnDataInAH";
    public static final String SelAssetReturnDataInAHTag = "SelAssetReturnDataInAH";
    public static final String[] SelAssetReturnDataInAHKeys = new String[]{
            "rotID",
            "udpID",
            "comCode",
            "cusID",
            "cseID"
    };
    public static final String[] SelAssetReturnDataInAHJson = new String[]{
            "arn_ID",
            "arn_ast_ID",
            "ast_Code",
            "rot_Code",
            "ast_Name",
            "arn_Type",
            "adh_DispatchNo",
            "adh_DispatchDate",
            "aah_Name",
            "atm_Code",
            "atm_Name",
            "arn_img",
            "arn_Remarks",
            "Status",
            "cus_Name",
            "ast_ARName",
            "cus_ARName"

    };
    //AH Asset LoadOut
    public static final String SelAssetLODataInAHPHP = "AssetActionHistory/GetAssetLoadOutAH";
    public static final String SelAssetLODataInAHTag = "SelAssetLODataInAH";
    public static final String[] SelAssetLODataInAHKeys = new String[]{
            "rotID",
            "udpID",
            "comCode",
            "cusID",
            "cseID",
            "Status"
    };
    public static final String[] SelAssetLODataInAHJson = new String[]{
            "adh_DispatchNo",
            "adh_ID",
            "adh_ast_ID",
            "ast_Code",
            "ast_Name",
            "cus_Code",
            "adh_cus_ID",
            "cus_Name",
            "adh_udp_ID",
            "adh_rot_ID",
            "adh_DispatchDate",
            "adh_Remarks",
            "Status",
            "adh_Signature",
            "adh_LOStatus",
            "Type"

    };
    //Asset  Count
    public static final String GetAssetManagementCountPhp = "AssetKPIService/GetAssetManagementCount";
    public static final String GetAssetManagementCountTag = "GetAssetManagementCount";
    public static final String[] GetAssetManagementCountKeys = new String[]{
            "rotID",
            "udpID",
            "comCode"

    };
    public static final String[] GetAssetManagementCountJson = new String[]{
            "AssetVistedCusCount",
            "AssetTrackedCount",
            "AssetNotTrackedCount",
            "NewAssetAddRequestCount",
            "NewAssetRemovalRequestCount"
    };

    //KPI Asset Removal Status Count
    public static final String GetAssetRemovalStatusCountKPIPHP = "AssetKPIService/GetAssetRemovalStatusCount";
    public static final String GetAssetRemovalStatusCountKPITag = "GetAssetRemovalStatusCount";
    public static final String[] GetAssetRemovalStatusCountKPIKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalStatusCountKPIJson = new String[]{
            "TodaysAssigned",
            "AssignedCus",
            "Collected" ,
            "CollectedCus",
            "NotCollected",
            "NotCollectedCus",
            "LODone",
            "LODoneCus",
            "LOPending",
            "LOPendingCus"

    };
    //KPI Asset Adding Status Count
    public static final String GetAssetAddStatusCountKpiPHP = "AssetKPIService/GetAssetAddStatusCount";
    public static final String GetAssetAddStatusCountKpiTag = "GetAssetAddStatusCountKpi";
    public static final String[] GetAssetAddStatusCountKpiKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetAddStatusCountKpiJson = new String[]{
            "TodaysDelivery",
            "DeliveryCus",
            "LIPending",
            "LIPendingCus",
            "LICompleted",
            "LICompletedCus",
            "Delivered",
            "DeliveredCus",
            "NotDelivered",
            "NotDeliveredCus",
            "NotProcessed",
            "NotProcessedCus",
            "CarryForward",
            "CarryForwardCus",
            "LODone",
            "LODoneCus"

    };
    // Send route seq End DAY Php Constants
    public static final String InsRouteSeqPHP = "Route/UpdRouteSequence";
    public static final String InsRouteSeqTag = "RouteSeq";
    public static final String[] InsRouteSeqRequestKeys = new String[]{
            "Routeid",
            "InvSeq",
            "OrdSeq",
            "ARSeq",
            "SalesRtnSeq",
            "AdvSeq",
            "rot_transferSeq",
            "SurveySeq",
            "PriceChangeSeq",
            "ComCode"
    };
    public static final String[] InsRouteSeqJson = new String[]{
            "Res",
            "Desc"

    };
    public static final String PostResReturnRequestBatchitemeditApprovalPHP = "Return/PostReturnRequestBatchitemeditApproval";
    public static final String PostResReturnRequestBatchitemeditApprovalTag = "ResReturnRequestBatchitemeditApproval";
    public static final String[] PostResReturnRequestBatchitemeditApprovalKeys = new String[]{

            "ReturnID",
            "Type",
            "userID",
            "udpID",
            "rotID",
            "ReturnType",
            "cus_ID",
            "ReqID",
            "status",
            "JSONString",
            "CompanyCode",
            "CseID"

    };
    public static final String[] PostResReturnRequestBatchitemeditApprovalJson = new String[]{
            "Mode",
            "Status",
            "TransID"
    };
    public static final String GetResReturnBatchApprovalHeaderStatusPHP = "Return/GetReturnBatchApprovalHeaderStatus";
    public static final String GetResReturnBatchApprovalHeaderStatusTag = "GetResReturnApprovalHeaderStatus";
    public static final String[] GetResReturnBatchApprovalHeaderStatusKeys = new String[]{
            "ReturnID",
            "userID"
    };
    public static final String[] GetResReturnBatchApprovalHeaderStatusJson = new String[]{
            "ApprovalReason",
            "ApprovalStatus"
    };

    public static final String GetResReturnApprovalBatchStatusPHP = "Return/GetRetrunBatchApprovalStatus";
    public static final String GetResReturnApprovalBatchStatusTag = "GetResReturnBatchApprovalStatus";
    public static final String[] GetResReturnApprovalBatchStatusKeys = new String[]{
            "ReturnID",
            "UserId"
    };
    public static final String[] GetResReturnApprovalBatchStatusJson = new String[]{
            "ApprovalStatus",
            "Products",
            "ReasonID",
            "InvoiceID",
            "BatchNumber",
            "Type",
            "rad_TransType",
            "prd_Spec"
    };
    // Start day device id approval
    public static final String InsDeviceIDApprovalRequestPHP = "Route/InsDeviceIDApprovalRequest";
    public static final String InsDeviceIDApprovalRequestTag = "InsDeviceIDApprovalRequest";
    public static final String[] InsDeviceIDApprovalRequestKeys = new String[]{
            "RotID",
            "DeviceID",
            "UsrID",
            "ComCode",
            "UdpId"
    };
    public static final String[] InsDeviceIDApprovalRequestJson = new String[]{
            "Res",
            "Desc",
            "TransID"

    };
    // Start day device id approval status
    public static final String SelDeviceIDApprovalStatusPHP = "Route/SelDeviceIDApprovalStatus";
    public static final String SelDeviceIDApprovalStatusTag = "InsDeviceIDApprovalRequest";
    public static final String[] SelDeviceIDApprovalStatusKeys = new String[]{
            "TransID"
    };
    public static final String[] SelDeviceIDApprovalStatusJson = new String[]{
            "Status",
            "Date",
            "Time",
            "UdpId"
    };
    //KPIAssetremoval ws
    public static final String GetAssetRemovalTodaysAssignedPHP = "AssetKPIService/GetAssetRemovalTodaysAssigned";
    public static final String GetAssetRemovalTodaysAssignedTag = "GetAssetRemovalTodaysAssigned";
    public static final String[] GetAssetRemovalTodaysAssignedKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalTodaysAssignedJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo",
            "assetARName",
            "cusARName"
    };
    public static final String GetAssetRemovalNotCollectedPHP = "AssetKPIService/GetAssetRemovalNotCollected";
    public static final String GetAssetRemovalNotCollectedTag = "GetAssetRemovalNotCollected";
    public static final String[] GetAssetRemovalNotCollectedKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalNotCollectedJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo",
            "assetARName",
            "cusARName"
    };
    public static final String GetAssetRemovalCollectedPHP = "AssetKPIService/GetAssetRemovalCollected";
    public static final String GetAssetRemovalCollectedTag = "GetAssetRemovalNotCollected";
    public static final String[] GetAssetRemovalCollectedKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalCollectedJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo",
            "assetARName",
            "cusARName"
    };
    public static final String GetAssetRemovalLDDonePHP = "AssetKPIService/GetAssetRemovalLDDone";
    public static final String GetAssetRemovalLDDoneTag = "GetAssetRemovalNotCollected";
    public static final String[] GetAssetRemovalLDDoneKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalLDDoneJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo",
            "assetARName",
            "cusARName"
    };
    public static final String GetAssetRemovalLDPendingPHP = "AssetKPIService/GetAssetRemovalLDPending";
    public static final String GetAssetRemovalLDPendingTag = "GetAssetRemovalNotCollected";
    public static final String[] GetAssetRemovalLDPendingKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRemovalLDPendingJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo"
    };
    // Database import request
    public static final String InsDatabaseImportRequestPHP = "Route/InsDatabaseImportRequest";
    public static final String InsDatabaseImportRequestTag = "InsDatabaseImportRequest";
    public static final String[] InsDatabaseImportRequestKeys = new String[]{
            "RotID",
            "UsrID",
            "UdpID",
            "ComCode"
    };
    public static final String[] InsDatabaseImportRequestJson = new String[]{
            "Res",
            "Desc",
            "TransID"
    };
    // Database import approval status
    public static final String SelDatabaseImportApprovalStatusPHP = "Route/SelDatabaseImportApprovalStatus";
    public static final String SelDatabaseImportApprovalStatusTag = "SelDatabaseImportApprovalStatus";
    public static final String[] SelDatabaseImportApprovalStatusKeys = new String[]{
            "TransID"
    };
    public static final String[] SelDatabaseImportApprovalStatusJson = new String[]{
            "Status",
            "Date",
            "Database"
    };
    //KPI Asset Adding Request Detail
    public static final String GetAssetAddStatusDetailsKpiPHP = "AssetKPIService/GetAssetAddStatusDetails";
    public static final String GetAssetAddStatusDetailsKpiTag = "GetAssetAddStatusDetailsKpi";
    public static final String[] GetAssetAddStatusDetailsKpiKeys = new String[]{
            "rotID",
            "Type"
    };
    public static final String[] GetAssetAddStatusDetailsKpiJson = new String[]{
            "assetCode",
            "assetName",
            "cusCode",
            "cusName",
            "assetSerialNo"

    };
    //Itemwise summary for Order request - last visit header
    public static final String GetOrderIWLastVisitHeaderPHP = "ItemWiseCustomerInsights/LastVisitOrderHeader";
    public static final String GetOrderIWLastVisitHeaderTag = "GetOrderIWLastVisitHeader";
    public static final String[] GetOrderIWLastVisitHeaderKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID"
};
    public static final String[] GetOrderIWLastVisitHeaderJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotOrder",
            "TotQty",
            "Item_ArName",
            "LastVisit",
            "Duration"

    };
    //Itemwise summary for Order request - last visit Detail
    public static final String GetOrderIWLastVisitDetailPHP = "ItemWiseCustomerInsights/LastVisitOrderDetail";
    public static final String GetOrderIWLastVisitDetailTag = "GetOrderIWLastVisitDetail";
    public static final String[] GetOrderIWLastVisitDetailKeys = new String[]{
            "OrdID",
            "ItemID",
            "CusID"
    };
    public static final String[] GetOrderIWLastVisitDetailJson = new String[]{
            "OrderNumber",
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",
            "Area_ID",
            "Area_Name",
            "ord_Type",
            "GrandTotal",
            "TotQty",
            "HigherUOM",
            "HigherQty",
            "LowerUOM",
            "LowerQty",
            "CreatedDate",
            "CreatedTime",
            "Area_ArName",
            "Cus_ArName",

    };
    //Itemwise summary for Order request - month till date and last thirty days header
    public static final String GetOrderIWMnthTillDatenLastThirtyDaysOrderPHP = "ItemWiseCustomerInsights/MnthTillDatenLastThirtyDaysOrder";
    public static final String GetOrderIWMnthTillDatenLastThirtyDaysOrderTag = "GetOrderIWMnthTillDatenLastThirtyDaysOrder";
    public static final String[] GetOrderIWMnthTillDatenLastThirtyDaysOrderKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID",
            "FromDate",
            "ToDate"
    };
    public static final String[] GetOrderIWMnthTillDatenLastThirtyDaysOrderJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotOrder",
            "TotQty",
            "Item_ArName"

    };
    //Itemwise summary for Order request - month till date and last thirty days detail
    public static final String GetOrderIWMnthTillDatenLastThirtyDaysOrderDetailPHP = "ItemWiseCustomerInsights/MnthTillDatenLastThirtyDaysORDetail";
    public static final String GetOrderIWMnthTillDatenLastThirtyDaysOrderDetailTag = "GetOrderIWMnthTillDatenLastThirtyDaysOrderDetail";
    public static final String[] GetOrderIWMnthTillDatenLastThirtyDaysOrderDetailKeys = new String[]{
            "OrdID",
            "ItemID",
            "CusID",
            "FromDate",
            "ToDate"
    };
    public static final String[] GetOrderIWMnthTillDatenLastThirtyDaysOrderDetailJson = new String[]{
            "Order_ID",
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",
            "Area_ID",
            "Area_Name",
            "Ord_Type",
            "GrandTotal",
            "TotQty",
            "HigherUOM",
            "HigherQty",
            "LowerUOM",
            "LowerQty",
            "CreatedDate",
            "CreatedTime",
            "Cus_ArName",
            "Area_ArName"
    };


    public static final String GetCouponSecurityHeaderPHP = "CouponApproval/CouponSecurityHeader";
    public static final String GetCouponSecurityHeaderTag = "CouponSecurityHeader";
    public static final String[] GetCouponSecurityHeaderKeys = new String[]{
            "cus_ID"
    };
    public static final String[] GetCouponSecurityHeaderJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CurrAvailableDeposit",
            "CurrRBStockValue",
            "TotCurrRBStockCount"
    };

    public static final String GetCouponSecurityDetailsPHP = "CouponApproval/CouponSecurityDetail";
    public static final String GetCouponSecurityDetailsTag = "CouponSecurityDetail";
    public static final String[] GetCouponSecurityDetailsKeys = new String[]{
            "cus_ID"
    };
    public static final String[] GetCouponSecurityDetailsJson = new String[]{
            "cusID",
            "prdId",
            "prdCode",
            "prdName",
            "DepositValue",
            "Quantity",
            "LineTotal",
            "ces_Inv_ID",
            "inv_InvoiceID"
    };

    //Route  settings
    public static final String RouteSettingHeaderPHP = "Master/RouteSettingHeader";
    public static final String RouteSettingHeaderTag = "RouteSettingHeader";
    public static final String[] RouteSettingHeaderKeys = new String[]{
            "RouteId",
            "RouteType"
    };
    public static final String[] RouteSettingHeaderJson = new String[]{
            "HeaderCode",
            "HeaderName"
    };

    //Route  settings Details
    public static final String GetRouteSettingHeaderDetailPHP = "master/RouteSettingHeaderDetail";
    public static final String GetRouteSettingHeaderDetailTag = "RouteSettingHeaderDetail";
    public static final String[] GetRouteSettingHeaderDetailKeys = new String[]{
            "RouteId",
            "RouteType",
            "HeaderCode"

    };
    public static final String[] GetRouteSettingHeaderDetailJson = new String[]{
            "SettingName",
            "ColumnName",
            "ValueText",
            "ColumnValue",
            "Type",
            "GroupCode"
    };

    //Route customer settings
    public static final String GetCustomerRouteSettingHeaderPHP = "Master/CustomerRouteSettingHeader";
    public static final String GetCustomerRouteSettingHeaderTag = "CustomerRouteSettingHeader";
    public static final String[] GetCustomerRouteSettingHeaderKeys = new String[]{
            "RouteId",
            "RouteType"
    };
    public static final String[] GetCustomerRouteSettingHeaderJson = new String[]{
            "HeaderCode",
            "HeaderName"
    };

    //Route customer settings Details
    public static final String GetCustomerRouteSettingHeaderDetailPHP = "Master/CustomerRouteSettingHeaderDetail";
    public static final String GetCustomerRouteSettingHeaderDetailTag = "CustomerRouteSettingHeaderDetail";
    public static final String[] GetCustomerRouteSettingHeaderDetailKeys = new String[]{
            "CusId",
            "RouteId",
            "RouteType",
            "HeaderCode"

    };
    public static final String[] GetCustomerRouteSettingHeaderDetailJson = new String[]{
            "SettingName",
            "ColumnName",
            "ValueText",
            "ColumnValue",
            "Type",
            "GroupCode"
    };
    //FrequentlyBoughtItems Sales
    public static final String FrequentlyBoughtItemsPHP = "Invoice/SelectFrequentlyBoughtItems";
    public static final String FrequentlyBoughtItemsTag = "FrequentlyBoughtItems";
    public static final String[] FrequentlyBoughtItemsRequestKeys = new String[]{
            "RotID",
            "CusID"
    };
    public static final String[] FrequentlyBoughtItemsJson = new String[]{

    };
    //KPI Security Deposit
    public static final String SecurityDepositKpiPHP = "CouponKPIService/SecurityDepositCusDetails";
    public static final String SecurityDepositKpiTag = "SecurityDepositCusDetails";
    public static final String[] SecurityDepositKpiKeys = new String[]{
            "RotID",
            "UsrID"
    };
    public static final String[] SecurityDepositKpiJson = new String[]{
            "CurrAvailableDeposit",
            "DepositValue",
            "Quantity",
            "LineTotal",
            "cusID",
            "cusCode",
            "cusName",
            "InvID",
            "InvoiceID",
            "CreatedDate",
            "CusArName"
    };

    //Active Coupon Customers in KPI
    public static final String KPISelectCouponCustomersPHP = "CouponKPIService/SelectCouponCustomers";
    public static final String KPISelectCouponCustomersTag = "SelectCouponCustomers";
    public static final String[] KPISelectCouponCustomersKeys = new String[]{
            "RotID",
            "UsrID"
    };
    public static final String[] KPISelectCouponCustomersJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArName"
    };

    // Itemwise sales on customer insight Last Month new
    public static final String GetMnthTillDatenLastThirtyDaysDetailInvoiceListPHP = "ItemWiseCustomerInsights/MnthTillDateLastThirtyDaysInvData";
    public static final String GetMnthTillDatenLastThirtyDaysDetailInvoiceListTag = "GetMnthTillDatenLastThirtyDaysHeader";
    public static final String[] GetMnthTillDatenLastThirtyDaysDetailInvoiceListKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID",
            "prd_ID",
            "FromDate",
            "ToDate"
    };
    public static final String[] GetMnthTillDatenLastThirtyDaysDetailInvoiceListJson = new String[]{
            "Cus_Code",
            "Cus_Name",
            "Inv_ID",
            "InvoiceID",
            "GrandTotal",
            "TotQty",
            "CreatedDate",
            "CreatedTime",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty"

    };
    // Itemwise sales on customer insight Last visit invoice
    public static final String GetLastVisitSalesInvoicesPHP = "ItemWiseCustomerInsights/LastVisitSalesInvoices";
    public static final String GetLastVisitSalesInvoicesTag = "GetMnthTillDatenLastThirtyDaysHeader";
    public static final String[] GetLastVisitSalesInvoicesListKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID",
            "prd_ID"

    };
    public static final String[] GetLastVisitSalesInvoicesJson = new String[]{
            "Cus_Code",
            "Cus_Name",
            "Inv_ID",
            "InvoiceID",
            "GrandTotal",
            "TotQty",
            "CreatedDate",
            "CreatedTime",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty"

    };
    // Itemwise order on customer insight Last visit invoice
    public static final String GetLastVisitOrderHeaderDataPHP = "ItemWiseCustomerInsights/LastVisitOrderHeaderData";
    public static final String GetLastVisitOrderHeaderDataTag = "LastVisitOrderHeaderData";
    public static final String[] GetLastVisitOrderHeaderDataKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID",
            "PrdID"
    };
    public static final String[] GetLastVisitOrderHeaderDataJson = new String[]{
            "ord_ID",
            "OrderNumber",
            "Cus_Code",
            "Cus_Name",
            "GrandTotal",
            "TotQty",
            "CreatedDate",
            "CreatedTime",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty",
            "Cus_ArName"

    };
    // Itemwise order on customer insight Last Month new
    public static final String GetMnthTillDatenLastThirtyDaysOrdDataPHP = "ItemWiseCustomerInsights/MnthTillDatenLastThirtyDaysOrdData";
    public static final String GetMnthTillDatenLastThirtyDaysOrdDataTag = "GetMnthTillDatenLastThirtyDaysHeader";
    public static final String[] GetMnthTillDatenLastThirtyDaysOrdDataKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID",
            "PrdID",
            "FromDate",
            "ToDate"
    };
    public static final String[] GetMnthTillDatenLastThirtyDaysOrdDataJson = new String[]{
            "Ord_ID",
            "OrderNumber",
            "Cus_Code",
            "Cus_Name",
            "GrandTotal",
            "TotQty",
            "CreatedDate",
            "CreatedTime",
            "HUOM",
            "HQty",
            "LUOM",
            "LQty"

    };
    //order status kpi order route
    public static final String GetDeliveryRoutePHP = "Order/GetDeliveryRoute";
    public static final String GetDeliveryRouteTag = "GetDeliveryRoute";
    public static final String[] GetDeliveryRouteKeys = new String[]{

    };
    public static final String[] GetDeliveryRouteJson = new String[]{
            "rot_ID",
            "rot_Code",
            "rot_Name"

    };


    //Kpi - Order delivery status count

    public static final String SelOrderDeliveryStatusCount = "KPIService/SelOrderDeliveryStatusCount";
    public static final String SelOrderDeliveryStatusCountTag = "SelOrderDeliveryStatusCount";
    public static final String[] SelOrderDeliveryStatusCountKeys = new String[]{
            "RotID",
            "UdpID"
    };
    public static final String[] SelOrderDeliveryStatusCountJson = new String[]{
            "TodaysDelCount",
            "PendingDelCount"
    };


    //Kpi - Order delivery status -todays delivery

    public static final String SelOrderTodaysDeliveryDetails = "KPIService/SelOrderTodaysDeliveryDetails";
    public static final String SelOrderTodaysDeliveryDetailsTag = "SelOrderTodaysDeliveryDetails";
    public static final String[] SelOrderTodaysDeliveryDetailsKeys = new String[]{
            "RotID",
            "UdpID"
    };
    public static final String[] SelOrderTodaysDeliveryDetailsJson = new String[]{
            "ord_ID",
            "OrderID",
            "Cus_ID",
            "Cus_Code",
            "Cus_Name",
            "Cus_NameArabic",
            "Date",
            "Time",
            "ExpectedDelDate",
            "DeliveryStatus",
            "AssignedRot",
            "IsAssigned"
    };

    //FrequentlyBoughtItems order
    public static final String FrequentlyBoughtItemsOrderPHP = "Invoice/SelectFrequentlyBoughtItemsOrder";
    public static final String FrequentlyBoughtItemsOrderTag = "FrequentlyBoughtItemsOrder";
    public static final String[] FrequentlyBoughtItemsOrderRequestKeys = new String[]{
            "RotID",
            "CusID"
    };
    public static final String[] FrequentlyBoughtItemsOrderJson = new String[]{

    };

}

