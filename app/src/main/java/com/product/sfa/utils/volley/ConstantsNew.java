package com.product.sfa.utils.volley;

/**m
 * Created by Ecosoft Solutions on 10,October,2025
 **/
public class ConstantsNew {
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
    public static final String JSON_ARRAY_ORDER_DETAIL = "OrderDetail";
    public static final String JSON_ARRAY_INCENTIVE = "IncentiveLevels";

    //Login PHP Constants
    public static final String loginPHP = "p_user_login.php";
    public static final String loginTag = "login";
    public static final String[] loginRequestKeys = new String[]{
            "Code",
            "Pass",
            "MAC",
            "Token",
            "datakey"
    };
    public static final String[] loginJson = new String[]{
            "usr_Name",//0
            "usrID",//1
            "rot_ID",//2
            "rot_Name",//3
            "rot_Code",//4
            "usr_Code",//5
            "Title",//6
            "rot_IsUnload",//7
            "usr_IsTrackingNeeded",//8
            "usr_TrackingDuration",//9
            "rot_AllowSetlmntDiscrepancy",//10
            "EnforceJP",//11
            "rot_EnableOdometer",//12
            "rot_OnCallColumns",//13
            "usr_ArabicName",//14
            "rot_ArabicName",//15
            "IsRoutineCheck",//16
            "Descr",//17
            "EnableloadinSign",//18
            "EnableloadTransferSign",//19
            "EnableLoadOutSign",//20
            "EnableSuggestedLODReq",//21
            "rot_Type",//22
            "rot_ProdModes",//23
            "isLoadTransfer",//24
            "isLoadReq",//25
            "isLoadInEdit",//26
            "rot_isLoadOutEdit",//27
            "isLoadOutExcessAllow",//28
            "rot_Settlement",//29
            "ReturnType",//30
            "EnableVehicle",//31
            "EnableHelper",//32
            "Helper1ID",//33
            "Helper2ID",//34
            "Helper1Name",//35
            "Helper2Name",//36
            "VehicleID",//37
            "VehicleNumber",//38
            "IsVehicleNo_Mand",//39
            "rot_HelperMand", //40
            "rot_CompanyCode", //41
            "com_BaseCurrency",//42
            "Helper1NameAr",  //43
            "Helper2NameAr",//44
            "VehicleNumberAr",//45
            "UpperDeno",//46
            "LowerDeno",//47
            "rot_EnableToolList",//48
            "rot_EnableDeviceIDApproval",//49
            "usr_Image"//50

    };

    //vehicle php constants

    public static final String GetVehiclePHP = "Master/GetVehicle";
    public static final String GetVehicleTag = "GetVehicle";
    public static final String[] GetVehicleRequestKeys = new String[]{
            "rotID"

    };
    public static final String[] GetVehicleJson = new String[]{
            "vehicleID", "vehicleNumber", "brand"
    };

    //Helper php constants

    public static final String GetHelperPHP = "Master/GetHelper";
    public static final String GetHelperTag = "GetHelper";
    public static final String[] GetHelperRequestKeys = new String[]{
            "rotID"

    };
    public static final String[] GetHelperJson = new String[]{
            "HelperID",
            "HelperCode",
            "HelperName",
            "ArHelperName"
    };
    // Send route seq Issue Php Constants
    public static final String InsAppExceptionsRouteSeqPHP = "Route/InsAppExceptions";
    public static final String InsAppExceptionsRouteSeqTag = "AppExceptions";
    public static final String[] InsAppExceptionsRouteSeqRequestKeys = new String[]{
            "rot_Code",
            "ExpMessage"
    };
    public static final String[] InsAppExceptionsRouteSeqJson = new String[]{
            "Res",
            "Desc"

    };


    /// off take last visit invoice
    public static final String SelLastCustomerVisitOfftakeInvoicePHP = "OfftakeInvoice/SelLastCustomerVisitOfftakeInvoice";
    public static final String SelLastCustomerVisitOfftakeInvoiceTag = "SelLastCustomerVisitOfftakeInvoice";
    public static final String[] SelLastCustomerVisitOfftakeInvoiceRequestKeys = new String[]{
            "RotID",
            "UdpID",
            "CseID",
            "CusID"
    };
    public static final String[] SelLastCustomerVisitOfftakeInvoiceJson = new String[]{
            "sal_ID",
            "sal_Number",
            "date",
            "prd_ID",
            "HUOM",
            "HUOM_ID",
            "HQty",
            "LUOM",
            "LUOM_ID",
            "LQty",
            "TotalQty"
    };


    // off take sales insertion
    public static final String InsOfftakeInvoiceDataPHP = "OfftakeInvoice/InsOfftakeInvoiceData";
    public static final String InsOfftakeInvoiceDataTag = "InsOfftakeInvoiceData";
    public static final String[] InsOfftakeInvoiceDataRequestKeys = new String[]{
            "RotID",
            "UdpID",
            "CseID",
            "InvID",
            "CusID",
            "ComCode",
            "JSONString"
    };
    public static final String[] InsOfftakeInvoiceDataJson = new String[]{
            "Res",
            "Title",
            "Descr"

    };

    // App home widget settings
    public static final String GetHomeSettingsPHP = "AppHome/HomeSettings";
    public static final String GetHomeSettingsTag = "HomeSettings";
    public static final String[] GetHomeSettingsKeys = new String[]{
            "rotID",
            "rotType"
    };
    public static final String[] GetHomeSettingsJson = new String[]{
            "rot_HomeScreenSettings"

    };
    // home  asset Return and deleverd count
    public static final String GetAssetRtnDelCountPHP = "AppHome/AssetRtnDelCount";
    public static final String GetAssetRtnDelCountTag = "AssetRtnDelCount";
    public static final String[] GetAssetRtnDelCountKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetRtnDelCountJson = new String[]{
            "AstRtnCount",
            "AstDelCount"

    };
    // App home merchandise - survey task count
    public static final String HomeMerchSurveyTaskPHP = "AppHome/MerchSurveyTaskCount";
    public static final String HomeMerchSurveyTaskTag = "AppHomeMerchSurveyTask";
    public static final String[] HomeMerchSurveyTaskKeys = new String[]{
            "rotID"
    };
    public static final String[] HomeMerchSurveyTaskJson = new String[]{
            "CompletedSurveyCount",
            "TotalSurveyCount",
            "CompletedTaskCount",
            "TotalTaskCount"
    };

    // App home overdue count
    public static final String SelOutstandingCountPHP = "KPIService/SelOutstandingCount";
    public static final String SelOutstandingCountTag = "SelOutstandingCount";
    public static final String[] SelOutstandingCountKeys = new String[]{
            "rotID"
    };
    public static final String[] SelOutstandingCountJson = new String[]{
            "Due",
            "TotalDue",
            "OverDue",
            "TotalOverDue",
            "OutStandingAmt",
            "TotalOutstanding"

    };
    // App home saleorder
    public static final String GetSalesQtnCountPHP = "AppHome/SalesQtnCount";
    public static final String GetSalesQtnCountTag = "SalesQtnCount";
    public static final String[] GetSalesQtnCountKeys = new String[]{
            "rotID"
    };
    public static final String[] GetSalesQtnCountJson = new String[]{

            "QuotationAmount",
            "QuotationCount"
    };


    // App home Todays Target
    public static final String TodaysSalesTargetPHP = "AppHome/TodaysSalesTarget";
    public static final String TodaysSalesTargetTag = "TodaysSalesTarget";
    public static final String[] TodaysSalesTargetKeys = new String[]{
            "rotID"
    };
    public static final String[] TodaysSalesTargetJson = new String[]{
            "TodayTarget",
            "TodayAchieved",
            "MoreVisitsNeeded"

    };

    // App home Monthly Target
    public static final String MonthlySalesTargetPHP = "AppHome/MonthlySalesTarget";
    public static final String MonthlySalesTargetTag = "MonthlySalesTarget";
    public static final String[] MonthlySalesTargetKeys = new String[]{
            "rotID",
            "Date"
    };

    public static final String[] MonthlySalesTargetJson = new String[]{
            "Month",
            "WorkingDays",
            "WorkedDays",
            "TargetAmount",
            "AchievedAmount",
            "MonthlyGapAmount",
            "AchievedPercent",
            "GapPercent"
    };
    // App home delivery count
    public static final String DeliveryCountPHP = "AppHome/DeliveryCount";
    public static final String DeliveryCountTag = "DeliveryCount";
    public static final String[] DeliveryCountKeys = new String[]{
            "rotID"
    };
    public static final String[] DeliveryCountJson = new String[]{
            "TodaysDeliveryCount",
            "PendingDeliveryCount",
            "ScheduledReturnCount",
            "TotalSchRtnCount",
            "TotalDelCount"


    };


    // App home dispatch order
    public static final String GetDispatchOrderCountPHP = "AppHome/DispatchOrderCount";
    public static final String GetDispatchOrderCountTag = "DispatchOrderCount";
    public static final String[] GetDispatchOrderCountKeys = new String[]{
            "rotID"
    };
    public static final String[] GetDispatchOrderCountJson = new String[]{
            "DispatchOrderCount",
            "DelPendingORCount"

    };
    // App ViewRouteMap
    public static final String ViewRouteMapPHP = "AppHome/GetRouteMap";
    public static final String ViewRouteMapTag = "GetRouteMap";
    public static final String[] ViewRouteMapKeys = new String[]{
            "UsrID"
    };
    public static final String[] ViewRouteMapJson = new String[]{
            "MapURL"
    };
    // App pending delivery and dispatched order count-customer detail
    public static final String OrderCountPHP = "AppCustomer/OrderCount";
    public static final String OrderCountTag = "OrderCount";
    public static final String[] OrderCountKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] OrderCountJson = new String[]{
            "DispatchOrderCount",
            "DelPendingOrderCount"
    };
    // App pending delivery and dispatched order count-customer detail
    public static final String GetAssetSummaryPHP = "AppCustomer/GetAssetSummary";
    public static final String GetAssetSummaryTag = "GetAssetSummary";
    public static final String[] GetAssetSummaryKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetAssetSummaryJson = new String[]{
            "AssetInstalled",
            "AssetRequest",
            "ReturnPending",
            "FlaggedForService",
            "ToDeliverToday"
    };

    // oustanding widget -customer detail
    public static final String GetAvgSaleAmountPHP = "AppCustomer/GetAvgSaleAmount";
    public static final String GetAvgSaleAmountTag = "GetAvgSaleAmount";
    public static final String[] GetAvgSaleAmountKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetAvgSaleAmountJson = new String[]{
            "AverageBasket",//0
            "Coverage",//1
            "Status",//2
            "AvgBasketMeaning",//3
            "CoverageMeaning",//4
            "StatusArabic",//5
            "AvgBasketArabicMeaning",//6
            "CoverageArabicMeaning"//7
    };
    //previous service history
    public static final String GetPreviousServiceHistoryPHP = "AppCustomer/GetPreviousServiceHistory";
    public static final String GetPreviousServiceHistoryTag = "GetPreviousServiceHistory";
    public static final String[] GetPreviousServiceHistoryKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetPreviousServiceHistoryJson = new String[]{
            "CreatedDate",
            "ComplaintTitle",
            "ComplaintType",
            "AssetName",
            "Status",
            "ServiceJobNumber",
            "ArComplaintTitle",
            "ArComplaintType",
            "ArAssetName",
            "ArStatus"

    };
    //manifest summary
    public static final String GetManifestSummaryPHP = "AppCustomer/GetManifestSummary";
    public static final String GetManifestSummaryTag = "GetManifestSummary";
    public static final String[] GetManifestSummaryKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetManifestSummaryJson = new String[]{
            "TotalOrders",
            "DeliveredOR",
            "NotDeliveredOR",
            "OrdDelPct"

    };
    // performance chart sales and collection -customer detail
    public static final String GetSalesARChartLastSixMonthsPHP = "AppCustomer/GetSalesARChartLastSixMonths";
    public static final String GetSalesARChartLastSixMonthsTag = "GetSalesChartLastSixMonths";
    public static final String[] GetSalesARChartLastSixMonthsKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetSalesARChartLastSixMonthsJson = new String[]{
            "MonthName",
            "SalesAmount",
            "CollectionAmount",
            "PerformanceStatus"
    };
    // OOS Review-customer detail
    public static final String GetCategoryOOSReviewPHP = "AppCustomer/GetCategoryOOSReview";
    public static final String GetCategoryOOSReviewTag = "GetCategoryOOSReview";
    public static final String[] GetCategoryOOSReviewKeys = new String[]{
            "rotID",
            "cusID"
    };
    public static final String[] GetCategoryOOSReviewJson = new String[]{
            "OOSItemCount",
            "OOSCategory"
    };

    //Upsell
    public static final String GetUpsellDataPHP = "AppCustomer/GetUpsellData";
    public static final String GetUpsellDataTag = "GetUpsellData";
    public static final String[] GetUpsellDataKeys = new String[]{
            "rotID",
            "cusID",
            "ComCode"
    };
    public static final String[] GetUpsellDataJson = new String[]{
            "prm_Number",
            "prm_Name",
            "prd_Code",
            "prd_Name",
            "Status",
            "ServiceJobNumber"
    };

    //Upsell
    public static final String GetCusDetailPHP = "ItemWiseCustomerInsights/GetCustomerLastVisitDetails";
    public static final String GetCusDetailTag = "GetCustomerLastVisitDetails";
    public static final String[] GetCusDetailKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID",
            "RotID"
    };
    public static final String[] GetCusDetailJson = new String[]{
            "LastVisit",
            "Duration",
            "GrandTotal",
            "TotQty"
    };
    //
    public static final String GetLastVisitSalesItemHeaderPHP = "ItemWiseCustomerInsights/LastVisitSalesItemHeader";
    public static final String GetLastVisitSalesItemHeaderTag = "LastVisitSalesItemHeader";
    public static final String[] GetLastVisitSalesItemHeaderKeys = new String[]{
            "udp_usr_ID",
            "udp_ID",
            "arh_cus_ID",
            "prd_ID"
    };
    public static final String[] GetLastVisitSalesItemHeaderJson = new String[]{
            "GrandTotal",
            "TotQty",
            "TotInvoice"
    };
    // cancel Database import approval
    public static final String CancelDatabaseImportPHP = "Route/CancelDatabaseImport";
    public static final String CancelDatabaseImportTag = "CancelDatabaseImport";
    public static final String[] CancelDatabaseImportKeys = new String[]{
            "HeaderID",
            "UserID"
    };
    public static final String[] CancelDatabaseImportJson = new String[]{
            "Res",
            "Desc",
            "TransID"
    };
    // AH spl price
    public static final String AHSelSpecialPriceRequestPHP = "ActionHistory/SelSpecialPriceRequest";
    public static final String AHSelSpecialPriceRequestTag = "SelSpecialPriceRequest";
    public static final String[] AHSelSpecialPriceRequestKeys = new String[]{
            "Cus_ID",
            "Rot_ID",
            "Cse_ID"
    };
    public static final String[] AHSelSpecialPriceRequestJson = new String[]{
            "spr_ID",
            "spr_Name",
            "spr_fromDate",
            "spr_toDate",
            "CreatedDate",
            "Status",
            "Current_Level",
            "StatusArabic",
            "spr_NameArabic"
    };
    // AH spl price
    public static final String AHSelSpecialPriceDetailsPHP = "ActionHistory/SelSpecialPriceDetails";
    public static final String AHSelSpecialPriceDetailsTag = "SelSpecialPriceDetails";
    public static final String[] AHSelSpecialPriceDetailsKeys = new String[]{
            "spd_spr_ID"
    };
    public static final String[] AHSelSpecialPriceDetailsJson = new String[]{
            "prd_Name",
            "prd_Code",
            "spd_HUOM",
            "spd_HPrice",
            "Status",
            "ChangedPrice",
            "prd_NameArabic",
            "StatusArabic"
    };

    public static final String BottleOverViewPHP = "CouponKPIService/SelCouponReturnEmptyBottleData";
    public static final String BottleOverViewTag = "SelCouponReturnEmptyBottleData";
    public static final String[] BottleOverViewKeys = new String[]{
            "RotID"
    };

    public static final String[] BottleOverViewJson = new String[]{
            "UdpID",
            "CusCode",
            "CusName",
            "PrdCode",
            "PrdName",
            "PrdSpec",
            "Qty"
    };

    public static final String SelCouponReturnEmptyBottleHeaderPHP = "CouponKPIService/SelCouponReturnEmptyBottleHeader";
    public static final String SelCouponReturnEmptyBottleHeaderTag = "SelCouponReturnEmptyBottleHeader";
    public static final String[] SelCouponReturnEmptyBottleHeaderKeys = new String[]{
            "RotID"
    };

    public static final String[] SelCouponReturnEmptyBottleHeaderJson = new String[]{
            "UdpID",
            "CusCode",
            "CusName",
            "InvoiceID",
            "cre_ID"
    };

    public static final String SelCouponReturnEmptyBottleDetailPHP = "CouponKPIService/SelCouponReturnEmptyBottleDetail";
    public static final String SelCouponReturnEmptyBottleDetailTag = "SelCouponReturnEmptyBottleDetail";
    public static final String[] SelCouponReturnEmptyBottleDetailKeys = new String[]{
            "cre_ID"
    };

    public static final String[] SelCouponReturnEmptyBottleDetailJson = new String[]{
            "PrdCode",
            "PrdName",
            "PrdSpec",
            "Qty"
    };

    // void Coupon
    public static final String voidCouponPHP = "CouponApproval/VoidCouponSalesInvoice";
    public static final String voidCouponTag = "voidCoupon";
    public static final String[] voidCouponReqKeys = new String[]{
            "sal_number",
            "sal_udp_ID",
            "VoidUser",
            "VoidMode",
            "VoidPlatform",
            "CompanyCode"
    };
    public static final String[] voidCouponJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };

    // Promotion
    public static final String SelDelPromotionsPHP = "DeliveryPromo/SelDelPromotions";
    public static final String SelDelPromotionsTag = "SelDelPromotions";
    public static final String[] SelDelPromotionsRequestKeys = new String[]{
            "ord_ID"
    };
    public static final String[] SelDelPromotionsJson = new String[]{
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
    public static final String SelDelPromoQualificationPHP = "DeliveryPromo/SelDelPromoQualification";
    public static final String SelDelPromoQualificationTag = "SelDelPromoQualification";
    public static final String[] SelDelPromoQualificationRequestKeys = new String[]{
            "ord_ID"
    };
    public static final String[] SelDelPromoQualificationJson = new String[]{
            "qlh_ID",
            "qld_prd_ID",
            "qlh_Name",
            "qlh_ArabicName",
            "qlh_Number"
    };

    // PromoAssignment
    public static final String SelDelPromoAssignmentPHP = "DeliveryPromo/SelDelPromoAssignment";
    public static final String SelDelPromoAssignmentTag = "SelDelPromoAssignment";
    public static final String[] SelDelPromoAssignmentRequestKeys = new String[]{
            "ord_ID"
    };
    public static final String[] SelDelPromoAssignmentJson = new String[]{
            "ash_ID",
            "asd_ash_ID",
            "ash_Name",
            "ash_ArabicName",
            "ash_Number"
    };

    // PromoRange
    public static final String SelDelPromoRangePHP = "DeliveryPromo/SelDelPromoRange";
    public static final String SelDelPromoRangeTag = "SelDelPromoRange";
    public static final String[] SelDelPromoRangeRequestKeys = new String[]{
            "ord_ID"
    };
    public static final String[] SelDelPromoRangeJson = new String[]{
            "prr_ID", //range id
            "prm_ID",  // promotion header id
            "prr_MinValue",
            "prr_MaxValue",
            "prr_Value",
            "prr_LimitValue"
    };
    // Order Delivery Cancel Approval
    public static final String OrderDelCancelApprovalPHP = "OrderCancel/OrderDelCancelApproval";
    public static final String OrderDelCancelApprovalTag = "OrderDelCancelApproval";
    public static final String[] OrderDelCancelApprovalKeys = new String[]{
            "ordID",
            "cus_ID",
            "rotID",
            "UserId",
            "udpID",
            "cseID",
            "ExpDelDate",
            "CompanyCode"
    };
    public static final String[] OrderDelCancelApprovalJson = new String[]{
            "Res",
            "Title",
            "TransID"

    };
    // Order Delivery Cancel Approval Status
    public static final String OrderDelCancelApprovalStatusPHP = "OrderCancel/OrderDelCancelApprovalStatus";
    public static final String OrderDelCancelApprovalStatusTag = "OrderDelCancelApprovalStatus";
    public static final String[] OrderDelCancelApprovalStatusKeys = new String[]{
            "TransID"
    };
    public static final String[] OrderDelCancelApprovalStatusJson = new String[]{
            "Status"

    };

    // void Coupon RetEmptyBottle
    public static final String voidRetEmptyCouponPHP = "CouponApproval/VoidCouponReturnEmptyBottles";
    public static final String voidRetEmptyCouponTag = "voidCoupon";
    public static final String[] voidRetEmptyCouponReqKeys = new String[]{
            "cre_TransactionId",
            "udp_ID",
            "VoidUser",
            "VoidMode",
            "VoidPlatform",
            "CompanyCode"

    };
    public static final String[] voidRetEmptyCouponJson = new String[]{
            "Res",
            "Title",
            "Descr"
    };
    //KPI Expiry Alert Batch Details
    public static final String SelectKPIBatchDetExpiryNotifyPHP = "KPIService/SelectKPIBatchDetExpiryNotify";
    public static final String SelectKPIBatchDetExpiryNotifyTag = "SelectKPIBatchDetExpiryNotify";
    public static final String[] SelectKPIBatchDetExpiryNotifyKeys = new String[]{
            "RotID",
            "Range",
            "CusID",
            "ItemID"
    };
    public static final String[] SelectKPIBatchDetExpiryNotifyJson = new String[]{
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

    //KPI Expiry Alert Invoice  Details
    public static final String SelectKPIBatchDetInvoicesPHP = "KPIService/SelectKPIBatchDetInvoices";
    public static final String SelectKPIBatchDetInvoicesTag = "SelectKPIBatchDetInvoices";
    public static final String[] SelectKPIBatchDetInvoicesKeys = new String[]{
            "RotID",
            "Range",
            "CusID",
            "ItemID",
            "BatchId"

    };
    public static final String[] SelectKPIBatchDetInvoicesJson = new String[]{
            "InvoiceNumber",
            "InvoiceDate",
            "InvoiceTime",
            "InvoiceQty",
            "InvoiceUOM"
    };
    //KPI Item Expiry Alert Customer List
    public static final String SelectKPIBatchExpiryNotifyCustomerPHP = "KPIService/SelectKPIBatchExpiryNotifyCustomers";
    public static final String SelectKPIBatchExpiryNotifyCustomerTag = "SelectKPIBatchExpiryNotifyCustomers";
    public static final String[] SelectKPIBatchExpiryNotifyCustomerKeys = new String[]{
            "RotID",
            "CompanyCode"
    };
    public static final String[] SelectKPIBatchExpiryNotifyCustomerJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArabicName"
    };

    //KPI Expiry Alert Header
    public static final String SelectKPIBatchExpiryNotifyPHP = "KPIService/SelectKPIBatchExpiryNotify";
    public static final String SelectKPIBatchExpiryNotifyTag = "SelectKPIBatchExpiryNotify";
    public static final String[] SelectKPIBatchExpiryNotifyKeys = new String[]{
            "Range",
            "RotID",
            "CompanyCode",
            "CusID"
    };
    public static final String[] SelectKPIBatchExpiryNotifyJson = new String[]{
            "BatchCount",
            "ItemCount",
            "ItemUOM",
            "ItemCode",
            "ItemId",
            "ItemName"
    };
    //KPI Itemwise Orders
    public static final String SelectKPIOrdersPHP = "KPIItemWise/SelectKPIOrders";
    public static final String SelectKPIOrdersTag = "SelectKPIOrders";
    public static final String[] SelectKPIOrdersKeys = new String[]{
            "UsrID",
            "UdpID",
            "CusID",
            "OrdID",
            "FromDate",
            "ToDate",
            "PrdID"
    };
    public static final String[] SelectKPIOrdersJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArbName",
            "GrandTotal",
            "OrderID",
            "TotQty",
            "OrdType",
            "AreName",
            "AreArbName",
            "HigherUOM",
            "LowerUOM",
            "HigherQty",
            "LowerQty"
    };

    //KPI Itemwise ALL Orders
    public static final String SelectKPIAllOrdersPHP = "KPIItemWise/SelectKPIAllOrders";
    public static final String SelectKPIAllOrdersTag = "SelectKPIAllOrders";
    public static final String[] SelectKPIAllOrdersKeys = new String[]{
            "PrdID",
            "FromDate",
            "ToDate",
            "UserId"
    };
    public static final String[] SelectKPIAllOrdersJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArbName",
            "GrandTotal",
            "OrderID",
            "TotQty",
            "OrdType",
            "AreName",
            "AreArbName",
            "HigherUOM",
            "LowerUOM",
            "HigherQty",
            "LowerQty"
    };
    //KPI Itemwise Orders
    public static final String KPIItemWiseOrderPHP = "KPIItemWise/KPIItemWiseOrder";
    public static final String KPIItemWiseOrderTag = "KPIItemWiseOrder";
    public static final String[] KPIItemWiseOrderKeys = new String[]{
            "UsrID",
            "FromDate",
            "ToDate",
            "CusID"
    };
    public static final String[] KPIItemWiseOrderJson = new String[]{
            "prd_ID",
            "prd_Code",
            "prd_Name",
            "prd_ArName",
            "GrandTotal",
            "TotOrder",
            "TotQty"
    };

    //KPI Itemwise Orders Customers
    public static final String KPICustomerOrdersPHP = "KPIItemWise/KPICustomerOrders";
    public static final String KPICustomerOrdersTag = "KPICustomerOrders";
    public static final String[] KPICustomerOrdersKeys = new String[]{
            "UsrID",
            "PrdID",
            "FromDate",
            "ToDate",
            "CusID"
    };
    public static final String[] KPICustomerOrdersJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArName",
            "GrandTotal",
            "TotOrder",
            "TotQty",
            "AreName",
            "AreArName",
            "OrdID",
            "OrdType",
            "PrdID",
    };
    public static final String SelActiveCouponsPHP = "CouponKPIService//SelActiveCoupons";
    public static final String SelActiveCouponsTag = "SelActiveCoupons";
    public static final String[] SelActiveCouponsKeys = new String[]{
            "CusID",
            "RotID"
    };
    public static final String[] SelActiveCouponsJson = new String[]{
            "cpmCode",
            "cpmName",
            "BookCount",
            "LeafCount"
    };
    public static final String CouponSecurityDepositDetailPHP = "CouponKPIService/CouponSecurityDepositDetail";
    public static final String CouponSecurityDepositDetailTag = "CouponSecurityDepositDetail";
    public static final String[] CouponSecurityDepositDetailKeys = new String[]{
            "CusID",
            "RotID"
    };
    public static final String[] CouponSecurityDepositDetailJson = new String[]{
            "prdId",
            "prdCode",
            "prdName",
            "DepositValue",
            "Quantity",
            "LineTotal",
            "cpmCode",
            "cpmName"
    };
    public static final String GetMerchCustomerDetailsPHP = "KPIMerchandising/GetMerchCustomerDetails";
    public static final String GetMerchCustomerDetailsTag = "GetMerchCustomerDetails";
    public static final String[] GetMerchCustomerDetailsKeys = new String[]{
            "RotID"

    };
    public static final String[] GetMerchCustomerDetailsJson = new String[]{
            "CusID",
            "CusCode",
            "CusName",
            "CusArName"
    };

    public static final String KPIForecastedIncentivePHP = "analytics/incentives/ForecastedIncentive";
    public static final String KPIForecastedIncentiveTag = "ForecastedIncentive";
    public static final String[] KPIForecastedIncentiveRequestKeys = new String[]{
            "rot_Code",
            "fromDate",
            "toDate"
    };
    public static final String[] KPIForecastedRequestJson = new String[]{
            "rot_Code",
            "MonthYear",
            "WorkedDays",
            "rmd_WorkingDays",
            "IncetiveCutOff",
            "TotalSales",
            "TotalSalesPerDay",
            "ExpSalesbyMonthEnd",
            "IncEligibleAmt",
            "LastSync",
            "Slabs"
            //  "SlabLevel","LevelWiseSales","LevelWiseSalesPerc","LevelWiseIncentiveEligibleAmount","IncentivePercentage","FinalIncentive"


    };
    public static final String KPILastMonthIncentivePHP = "KPIMerchandising/LastMonthIncentives";
    public static final String KPILastMonthIncentiveTag = "ForecastedIncentive";
    public static final String[] KPILastMonthIncentiveRequestKeys = new String[]{
            "rotID",
            "Month"
    };
    public static final String[] KPILastMonthIncentiveRequestJson = new String[]{
            "rotCode",
            "Month",
            "IncetiveCutOff",
            "inh_TotalSales",
            "inh_TotalCalculatedIncentive",
            "inh_TotalApprovedIncentive",
            "CreatedDate",
            "ModifiedDate",
            "ClosedBy",
            "ClosingTime",
            "ClosingStatus",
            "IncentiveLevels"
    };

    public static final String[] KPILastMonthIncentiveLevelJson = new String[]{
            "Level",
            "ind_SalesValue",
            "ind_Incentive",
            "ind_ApprovedIncentiveAmount"
    };
    // Delivery - convert cash to credit / credit to cash
    public static final String InsCashOrderApprovalPHP = "CashOrder/InsCashOrderApproval";
    public static final String InsCashOrderApprovalTag = "InsCashOrderApproval";
    public static final String[] InsCashOrderApprovalKeys = new String[]{
            "ordID",
            "cusID",
            "rotID",
            "UserId",
            "udpID",
            "cseID",
            "CompanyCode"

    };
    public static final String[] InsCashOrderApprovalJson = new String[]{
            "Res",
            "Title",
            "TransID"
    };

    // Delivery - convert cash to credit / credit to cash approval status
    public static final String CashOrderApprovalStatusPHP = "CashOrder/CashOrderApprovalStatus";
    public static final String CashOrderApprovalStatusTag = "InsCashOrderApproval";
    public static final String[] CashOrderApprovalStatusKeys = new String[]{
            "TransID"

    };
    public static final String[] CashOrderApprovalStatusJson = new String[]{
            "Status",
            "ID"

    };


    // Delivery note conversion approval (delivery and invoice swapping)
    public static final String InsDocTypeChangeApprovalPHP = "DocTypeChange/InsDocTypeChangeApproval";
    public static final String InsDocTypeChangeApprovalTag = "InsDocTypeChangeApproval";
    public static final String[] InsDocTypeChangeApprovalKeys = new String[]{
            "ordID",
            "cusID",
            "rotID",
            "UserId",
            "udpID",
            "cseID",
            "CompanyCode"

    };
    public static final String[] InsDocTypeChangeApprovalJson = new String[]{
            "Res",
            "Title",
            "TransID"
    };

    // Delivery note conversion approval status(delivery and invoice swapping)
    public static final String DocTypeChangeApprovalStatusPHP = "DocTypeChange/DocTypeChangeApprovalStatus";
    public static final String DocTypeChangeApprovalStatusTag = "DocTypeChangeApprovalStatus";
    public static final String[] DocTypeChangeApprovalStatusKeys = new String[]{
            "TransID"

    };
    public static final String[] DocTypeChangeApprovalStatusJson = new String[]{
            "Status",
            "ID"

    };
    public static final String GetSelPrevInvoiceHeaderPhp = "KPIService/GetPrevInvoiceHeaderKPI_Batch";
    public static final String GetSelPrevInvoiceHeaderTag = "GetPrevInvoiceHeaderKPI";
    public static final String[] GetSelPrevInvoiceHeaderKeys = new String[]{
            "rot_ID",
            "cusid",
            "InvNum",
            "fromdate",
            "todate"

    };
    public static final String[] GetSelPrevInvoiceHeaderJson = new String[]{
            "ID",
            "InvoiceNo",
            "cusName",
            "cusArName",
            "cusCode",
            "Date",
            "Time",
            "Status",
            "Attachment",
            "Signature",
            "InvAmount",
            "PaymentType",
            "Balance",
            "PaidAmount",
            "transType",
            "ArabicStatus"
    };

    public static final String GetSelPrevInvoiceDetailPhp = "KPIService/SelectPrevInvoiceDetail_Batch";
    public static final String GetSelPrevInvoiceDetailTag = "GetSelPrevInvoiceDetail";
    public static final String[] GetSelPrevInvoiceDetailKeys = new String[]{
            "ID"

    };
    public static final String[] GetSelPrevInvoiceDetailJson = new String[]{
            "ID",
            "InvoiceNo",
            "cusName",
            "cusArName",
            "cusCode",
            "Date",
            "Time",
            "Status"
    };
    public static final String GetSelRouteCustomerPhp = "KPIService/GetRouteCustomer";
    public static final String GetSelRouteCustomerTag = "GetSelRouteCustomer";
    public static final String[] GetSelRouteCustomerKeys = new String[]{

            "ROTID"

    };
    public static final String[] GetSelRouteCustomerJson = new String[]{
            "cus_ID",
            "cus_code",
            "cus_Name",
            "cus_NameArabic"
    };

    public static final String GetAssetReturnedvanDataPhp = "AssetLoadOut/GetAssetReturnVanData";
    public static final String GetAssetReturnedvanDataTag = "GetAssetReturnVanData";
    public static final String[] GetAssetReturnedvanDataKeys = new String[]{
            "arn_cus_ID",
            "arn_rot_ID"
    };
    public static final String[] GetAssetReturnedvanDataVanJson = new String[]{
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
    //Multiple start day approval

    public static final String InsMultipleStartEnableApproval = "MultipleStartDayApproval/InsMultipleStartEnableApproval";
    public static final String InsMultipleStartEnableApprovalTag = "InsMultipleStartEnableApproval";
    public static final String[] InsMultipleStartEnableApprovalKeys = new String[]{
            "rotID",
            "UserId",
            "DeviceInfo",// [ Model,ModelNumber,InternalMemory,RemainingInternalMemory,OS_Version,OS_Model,TotalRAM,AvailableRAM]
            "CompanyCode"
    };
    public static final String[] InsMultipleStartEnableApprovalJson = new String[]{
            "Res",
            "Title",
            "TransID"
    };
    //Multiple start day approval status
    public static final String MultipleStartEnableApprovalStatus = "MultipleStartDayApproval/MultipleStartEnableApprovalStatus";
    public static final String MultipleStartEnableApprovalStatusTag = "InsMultipleStartEnableApproval";
    public static final String[] MultipleStartEnableApprovalStatusKeys = new String[]{
            "TransID"
    };
    public static final String[] MultipleStartEnableApprovalStatusJson = new String[]{
            "Status"
    };
    public static final String SelWarehouseStockInPHP = "StockIn/SelWarehouseStockIn";
    public static final String SelWarehouseStockInTag = "SelWarehouseStockIn";
    public static final String[] SelWarehouseStockInKeys = new String[]{
            "rot_ID",
            "UserID",

    };
    public static final String[] SelWarehouseStockInJson = new String[]{
            "prd_ID",
            "Qty"
    };
//    NewInventory count
    public static final String SelLoadCountsPHP = "Inventory/SelLoadCounts";
    public static final String SelLoadCountsTag = "SelLoadCounts";
    public static final String[] SelLoadCountsKeys = new String[]{
            "RotID",
            "UsrID",
            "UdpID"

    };
    public static final String[] SelLoadCountsJson = new String[]{
            "Total",
            "Completed",
            "Pending",
            "Waiting"
    };

    //    NewInventory recentActivity
    public static final String SelRecentActivityPHP = "Inventory/SelRecentActivity";
    public static final String SelRecentActivityTag = "SelRecentActivity";
    public static final String[] SelRecentActivityKeys = new String[]{
            "RotID",
            "UsrID",
            "UdpID"

    };
    public static final String[] SelRecentActivityJson = new String[]{
            "Type",
            "CreatedDate",
            "TransactionID"
    };
    public static final String GetAssetLoadInStatusPHP = "AssetAddRequest/GetAssetLoadInStatus";
    public static final String GetAssetLoadInStatusTag = "GetAssetLoadInStatus";
    public static final String[] GetAssetLoadInStatusKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetLoadInStatusJson = new String[]{
            "LICompleted",
            "LIPending"
    };
    public static final String GetAssetLoadOutStatusPHP = "AssetAddRequest/GetAssetLoadOutStatus";
    public static final String GetAssetLoadOutStatusTag = "GetAssetLoadOutStatus";
    public static final String[] GetAssetLoadOutStatusKeys = new String[]{
            "rotID",
            "Status"
    };
    public static final String[] GetAssetLoadOutStatusJson = new String[]{
            "LOCompleted",
            "LOPending"
    };
 public static final String GetAssetTodaysActivityCountPHP = "AssetLoadOut/GetAssetTodaysActivityCount";
    public static final String GetAssetTodaysActivityCountTag = "GetAssetTodaysActivityCount";
    public static final String[] GetAssetTodaysActivityCountKeys = new String[]{
            "rotID"
    };
    public static final String[] GetAssetTodaysActivityCountJson = new String[]{
            "LoadOutCount",
            "LoadInCount",
            "AssetInVanCount"
    };
    public static final String SelSecurityDepositHeaderCountPHP = "CouponKPIService/SelSecurityDepositHeaderCount";
    public static final String SelSecurityDepositHeaderCountTag = "SelSecurityDepositHeaderCount";
    public static final String[] SelSecurityDepositHeaderCountKeys = new String[]{
            "CusID",
            "RotID"
    };
    public static final String[] SelSecurityDepositHeaderCountJson = new String[]{
            "CusCode",
            "CusName",
            "CurrAvailableDeposit",
            "CurrRBStockValue"
    };
    //KPI Expiry Notification Customers
    public static final String SelectExpiryNotificationCustomersPHP = "KPIService/SelectExpiryNotificationCustomers";
    public static final String SelectExpiryNotificationCustomersTag = "SelectExpiryNotificationCustomers";
    public static final String[] SelectExpiryNotificationCustomersKeys = new String[]{
            "RotID"
    };
    public static final String[] SelectExpiryNotificationCustomersJson = new String[]{
            "CusCode",
            "CusName",
            "CusID",
            "cusArName"
    };

    //Kpi - outstanding pdf

    public static final String SelOutstandingPDF = "OutstandingPDF/GetOutstandingPDF";
    public static final String SelOutstandingPDFTag = "SelOutstandingPDFTag";
    public static final String[] SelOutstandingPDFKeys = new String[]{
            "rotID",
            "cusID",
            "Status"
    };
    public static final String[] SelOutstandingPDFJson = new String[]{
            "PDFurl"
    };



    public static final String CancelOverrideOnlinePHP = "OverrideOnline/CancelOverrideOnline";
    public static final String CancelOverrideOnlineTag = "CancelOverrideOnline";
    public static final String[] CancelOverrideOnlineKeys = new String[]{
            "HeaderID",
            "UserID"
    };
    public static final String[] CancelOverrideOnlineJson = new String[]{
            "Res",
            "Desc",
            "TransID",
    };
    //Kpi - Order delivery status - pending deliveries

    public static final String SelOrderPendingDeliveryDetails = "KPIService/SelOrderPendingDeliveryDetails";
    public static final String SelOrderPendingDeliveryDetailsTag = "SelOrderPendingDeliveryDetails";
    public static final String[] SelOrderPendingDeliveryDetailsKeys = new String[]{
            "RotID",
            "UdpID"
    };
    public static final String[] SelOrderPendingDeliveryDetailsJson = new String[]{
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
    public static final String GetTopFiveOrdItemsPHP = "ItemWiseCustomerInsights/GetTopFiveOrdersLastThirtyDays";
    public static final String GetTopFiveOrdItemsTag = "GetTopFiveOrdersLastThirtyDays";
    public static final String[] GetTopFiveOrdItemsKeys = new String[]{
            "udp_usr_id",
            "udp_ID",
            "arh_cus_ID",
            "FromDate",
            "ToDate"

    };
    public static final String[] GetTopFiveOrdItemsJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotQty",
            "TotInvoice",
            "Item_ArName"

    };

    public static final String GetTopFiveItemsPHP = "ItemWiseCustomerInsights/GetTopFiveItemsLastThirtyDays";
    public static final String GetTopFiveItemsTag = "GetTopFiveItemsLastThirtyDays";
    public static final String[] GetTopFiveItemsKeys = new String[]{
            "udp_usr_id",
            "udp_ID",
            "arh_cus_ID",
            "FromDate",
            "ToDate"

    };
    public static final String[] GetTopFiveItemsJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotQty",
            "TotInvoice",
            "Item_ArName"

    };
    public static final String GetTopFiveBadItemsPHP = "ItemWiseCustomerInsights/GetTopFiveBadReturns";
    public static final String GetTopFiveBadItemsTag = "GetTopFiveBadReturns";
    public static final String[] GetTopFiveBadItemsKeys = new String[]{
            "udp_usr_id",
            "udp_ID",
            "arh_cus_ID",
            "FromDate",
            "ToDate"

    };
    public static final String[] GetTopFiveBadItemsJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotQty",
            "TotInvoice",
            "Item_ArName"

    };
    public static final String GetTopFiveGoodItemsPHP = "ItemWiseCustomerInsights/GetTopFiveGoodReturns";
    public static final String GetTopFiveGoodItemsTag = "GetTopFiveGoodReturns";
    public static final String[] GetTopFiveGoodItemsKeys = new String[]{
            "udp_usr_id",
            "udp_ID",
            "arh_cus_ID",
            "FromDate",
            "ToDate"

    };
    public static final String[] GetTopFiveGoodItemsJson = new String[]{
            "Item_ID",
            "Item_Code",
            "Item_Name",
            "GrandTotal",
            "TotQty",
            "TotInvoice",
            "Item_ArName"

    };
}