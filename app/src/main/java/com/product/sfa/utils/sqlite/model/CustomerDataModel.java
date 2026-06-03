package com.product.sfa.utils.sqlite.model;

import java.util.Date;

public class CustomerDataModel {
    String trn_ID;
    String trn_Name;
    String trn_OrderSeq;
    String orddata;
    String invdata;

    public String getRcs_DelNoteInvoiceType() {
        return Rcs_DelNoteInvoiceType;
    }

    public void setRcs_DelNoteInvoiceType(String rcs_DelNoteInvoiceType) {
        Rcs_DelNoteInvoiceType = rcs_DelNoteInvoiceType;
    }

    String Rcs_DelNoteInvoiceType;

    public String getRcs_CusDetSettings() {
        return rcs_CusDetSettings;
    }

    public void setRcs_CusDetSettings(String rcs_CusDetSettings) {
        this.rcs_CusDetSettings = rcs_CusDetSettings;
    }

    String rcs_CusDetSettings;

    public String getLocDistance() {
        return locDistance;
    }

    public void setLocDistance(String locDistance) {
        this.locDistance = locDistance;
    }

    String IsDelivery;
    String rcs_AvailableCreditLimitPercentage;

    public String getRcs_AvailableCreditLimitPercentage() {
        return rcs_AvailableCreditLimitPercentage;
    }

    public void setRcs_AvailableCreditLimitPercentage(String rcs_AvailableCreditLimitPercentage) {
        this.rcs_AvailableCreditLimitPercentage = rcs_AvailableCreditLimitPercentage;
    }
    String rcs_EnableRetPriceChange,locDistance;

    public String getRcs_EnableRetPriceChange() {
        return rcs_EnableRetPriceChange;
    }

    public void setRcs_EnableRetPriceChange(String rcs_EnableRetPriceChange) {
        this.rcs_EnableRetPriceChange = rcs_EnableRetPriceChange;
    }

    public String getRcs_EnableRetPriceChangeApproval() {
        return rcs_EnableRetPriceChangeApproval;
    }

    public void setRcs_EnableRetPriceChangeApproval(String rcs_EnableRetPriceChangeApproval) {
        this.rcs_EnableRetPriceChangeApproval = rcs_EnableRetPriceChangeApproval;
    }

    String rcs_EnableRetPriceChangeApproval;



    public String getRcs_SalesInvoiceOptions() {
        return rcs_SalesInvoiceOptions;
    }

    public void setRcs_SalesInvoiceOptions(String rcs_SalesInvoiceOptions) {
        this.rcs_SalesInvoiceOptions = rcs_SalesInvoiceOptions;
    }

    String rcs_SalesInvoiceOptions;

    public String getRcs_EnableMultipleCurrencyAR() {
        return rcs_EnableMultipleCurrencyAR;
    }

    public void setRcs_EnableMultipleCurrencyAR(String rcs_EnableMultipleCurrencyAR) {
        this.rcs_EnableMultipleCurrencyAR = rcs_EnableMultipleCurrencyAR;
    }

    public String getRcs_EnableMultipleCurrencySL() {
        return rcs_EnableMultipleCurrencySL;
    }

    public void setRcs_EnableMultipleCurrencySL(String rcs_EnableMultipleCurrencySL) {
        this.rcs_EnableMultipleCurrencySL = rcs_EnableMultipleCurrencySL;
    }

    String rcs_EnableMultipleCurrencyAR;
    String rcs_EnableMultipleCurrencySL;

    public String getCsh_DueDateSettings() {
        return csh_DueDateSettings;
    }

    public void setCsh_DueDateSettings(String csh_DueDateSettings) {
        this.csh_DueDateSettings = csh_DueDateSettings;
    }

    String csh_DueDateSettings;


    public String getIsDelivery() {
        return IsDelivery;
    }

    public void setIsDelivery(String isDelivery) {
        IsDelivery = isDelivery;
    }

    public String getIsReturn() {
        return IsReturn;
    }

    public void setIsReturn(String isReturn) {
        IsReturn = isReturn;
    }

    String ardata;
    String cus_area_name,IsReturn;

    public String getTrn_arName() {
        return trn_arName;
    }

    public void setTrn_arName(String trn_arName) {
        this.trn_arName = trn_arName;
    }

    String trn_arName;

    public String getRcs_MinSalesValue() {
        return rcs_MinSalesValue;
    }

    public void setRcs_MinSalesValue(String rcs_MinSalesValue) {
        this.rcs_MinSalesValue = rcs_MinSalesValue;
    }

    String rcs_MinSalesValue;
    public String getRcs_EnableRdcInvcountHCAR() {
        return rcs_EnableRdcInvcountHCAR;
    }

    public void setRcs_EnableRdcInvcountHCAR(String rcs_EnableRdcInvcountHCAR) {
        this.rcs_EnableRdcInvcountHCAR = rcs_EnableRdcInvcountHCAR;
    }

    String rcs_EnableRdcInvcountHCAR;
    public String getRcs_SecurityDepositApproval() {
        return rcs_SecurityDepositApproval;
    }

    public void setRcs_SecurityDepositApproval(String rcs_SecurityDepositApproval) {
        this.rcs_SecurityDepositApproval = rcs_SecurityDepositApproval;
    }

    String rcs_SecurityDepositApproval;

    public String getEnable_cash_deposit() {
        return enable_cash_deposit;
    }

    public void setEnable_cash_deposit(String enable_cash_deposit) {
        this.enable_cash_deposit = enable_cash_deposit;
    }

    String enable_cash_deposit;

    public String getIs_coupon() {
        return is_coupon;
    }

    public void setIs_coupon(String is_coupon) {
        this.is_coupon = is_coupon;
    }

    String is_coupon;

    public String getCus_area_name() {
        return cus_area_name;
    }

    public void setCus_area_name(String cus_area_name) {
        this.cus_area_name = cus_area_name;
    }

    public String getCus_type_name() {
        return cus_type_name;
    }

    public void setCus_type_name(String cus_type_name) {
        this.cus_type_name = cus_type_name;
    }

    String cus_type_name;

    public String getCus_end_status() {
        return cus_end_status;
    }

    public void setCus_end_status(String cus_end_status) {
        this.cus_end_status = cus_end_status;
    }

    String cus_end_status;

    public String getOrddata() {
        return orddata;
    }

    public void setOrddata(String orddata) {
        this.orddata = orddata;
    }

    public String getInvdata() {
        return invdata;
    }

    public void setInvdata(String invdata) {
        this.invdata = invdata;
    }

    public String getArdata() {
        return ardata;
    }

    public void setArdata(String ardata) {
        this.ardata = ardata;
    }

    public String getEnableSuggestedOrd() {
        return EnableSuggestedOrd;
    }

    public void setEnableSuggestedOrd(String enableSuggestedOrd) {
        EnableSuggestedOrd = enableSuggestedOrd;
    }

    public String getEnableSuggestedSales() {
        return EnableSuggestedSales;
    }

    public void setEnableSuggestedSales(String enableSuggestedSales) {
        EnableSuggestedSales = enableSuggestedSales;
    }

    public String getEnableQuotation() {
        return EnableQuotation;
    }

    public void setEnableQuotation(String enableQuotation) {
        EnableQuotation = enableQuotation;
    }

    String EnableSuggestedOrd;
    String EnableSuggestedSales;
    String EnableQuotation;
    String rcs_EnableRecentOrder,enableLPONumber,lpoNumberMand;

    public String getEnableLPONumber() {
        return enableLPONumber;
    }

    public void setEnableLPONumber(String enableLPONumber) {
        this.enableLPONumber = enableLPONumber;
    }

    public String getLpoNumberMand() {
        return lpoNumberMand;
    }

    public void setLpoNumberMand(String lpoNumberMand) {
        this.lpoNumberMand = lpoNumberMand;
    }

    public String getEnable_instant_delivery() {
        return enable_instant_delivery;
    }

    public void setEnable_instant_delivery(String enable_instant_delivery) {
        this.enable_instant_delivery = enable_instant_delivery;
    }



    String enable_instant_delivery;

    public String getRcs_option_for_full_delivery() {
        return rcs_option_for_full_delivery;
    }

    public void setRcs_option_for_full_delivery(String rcs_option_for_full_delivery) {
        this.rcs_option_for_full_delivery = rcs_option_for_full_delivery;
    }

    String rcs_option_for_full_delivery;
    public String getRcs_enforce_buy_back_free() {
        return rcs_enforce_buy_back_free;
    }

    public void setRcs_enforce_buy_back_free(String rcs_enforce_buy_back_free) {
        this.rcs_enforce_buy_back_free = rcs_enforce_buy_back_free;
    }

    String rcs_enforce_buy_back_free;

    public String getRcs_EnableFreeSampleOrder() {
        return rcs_EnableFreeSampleOrder;
    }

    public void setRcs_EnableFreeSampleOrder(String rcs_EnableFreeSampleOrder) {
        this.rcs_EnableFreeSampleOrder = rcs_EnableFreeSampleOrder;
    }

    String rcs_EnableFreeSampleOrder;

    public String getRcs_EnableRecentOrder() {
        return rcs_EnableRecentOrder;
    }

    public void setRcs_EnableRecentOrder(String rcs_EnableRecentOrder) {
        this.rcs_EnableRecentOrder = rcs_EnableRecentOrder;
    }

    public String getRcs_EnableRecentSales() {
        return rcs_EnableRecentSales;
    }

    public void setRcs_EnableRecentSales(String rcs_EnableRecentSales) {
        this.rcs_EnableRecentSales = rcs_EnableRecentSales;
    }

    String rcs_EnableRecentSales;

    public String getTrn_ID() {
        return trn_ID;
    }

    public void setTrn_ID(String trn_ID) {
        this.trn_ID = trn_ID;
    }

    public String getTrn_Name() {
        return trn_Name;
    }

    public void setTrn_Name(String trn_Name) {
        this.trn_Name = trn_Name;
    }

    public String getTrn_OrderSeq() {
        return trn_OrderSeq;
    }

    public void setTrn_OrderSeq(String trn_OrderSeq) {
        this.trn_OrderSeq = trn_OrderSeq;
    }

    public String getTrn_Enable() {
        return trn_Enable;
    }

    public void setTrn_Enable(String trn_Enable) {
        this.trn_Enable = trn_Enable;
    }

    public String getTrn_AppIndex() {
        return trn_AppIndex;
    }

    public void setTrn_AppIndex(String trn_AppIndex) {
        this.trn_AppIndex = trn_AppIndex;
    }

    String trn_Enable;
    String trn_AppIndex;
    String IsActivityManagement;

    public String getIsActivityManagement() {
        return IsActivityManagement;
    }

    public void setIsActivityManagement(String isActivityManagement) {
        IsActivityManagement = isActivityManagement;
    }

    public String getIsCustomerService() {
        return IsCustomerService;
    }

    public void setIsCustomerService(String isCustomerService) {
        IsCustomerService = isCustomerService;
    }

    String IsCustomerService;


    public String getIs_order_promo() {
        return is_order_promo;
    }

    public void setIs_order_promo(String is_order_promo) {
        this.is_order_promo = is_order_promo;
    }

    private String EnableCusDocExpiryAlert,AlertDays,ExpiryDate;

    public String getEnableCusDocExpiryAlert() {
        return EnableCusDocExpiryAlert;
    }

    public void setEnableCusDocExpiryAlert(String enableCusDocExpiryAlert) {
        EnableCusDocExpiryAlert = enableCusDocExpiryAlert;
    }

    public String getAlertDays() {
        return AlertDays;
    }

    public void setAlertDays(String alertDays) {
        AlertDays = alertDays;
    }

    private String cus_ID;
    private String cat_NAME;
    private String GroupCode;
    private String FGSeperate;
    private String IsFS;
    private String INVOICE_MODE;

    public String getINVOICE_MODE() {
        return INVOICE_MODE;
    }

    public void setINVOICE_MODE(String INVOICE_MODE) {
        this.INVOICE_MODE = INVOICE_MODE;
    }

    private String rcs_FSFeatures;
    private String NegativeInvoiceAmt;
    String ARManual;
    String rcs_enable_pd_approval;
    String rcs_EnableOrdPriceChange;
    String rcs_EnableDelPriceChange;

    public String getRcs_EnableDelPriceChange() {
        return rcs_EnableDelPriceChange;
    }

    public void setRcs_EnableDelPriceChange(String rcs_EnableDelPriceChange) {
        this.rcs_EnableDelPriceChange = rcs_EnableDelPriceChange;
    }

    public String getRcs_EnableOrdPriceChange() {
        return rcs_EnableOrdPriceChange;
    }

    public void setRcs_EnableOrdPriceChange(String rcs_EnableOrdPriceChange) {
        this.rcs_EnableOrdPriceChange = rcs_EnableOrdPriceChange;
    }

    public String getRcs_enable_pd_approval() {
        return rcs_enable_pd_approval;
    }

    public void setRcs_enable_pd_approval(String rcs_enable_pd_approval) {
        this.rcs_enable_pd_approval = rcs_enable_pd_approval;
    }

    public String getRcs_enable_price_change_approval() {
        return rcs_enable_price_change_approval;
    }

    public void setRcs_enable_price_change_approval(String rcs_enable_price_change_approval) {
        this.rcs_enable_price_change_approval = rcs_enable_price_change_approval;
    }

    String rcs_enable_price_change_approval;
    String rcs_enable_price_change;

    public String getRcs_enable_price_change() {
        return rcs_enable_price_change;
    }

    public void setRcs_enable_price_change(String rcs_enable_price_change) {
        this.rcs_enable_price_change = rcs_enable_price_change;
    }

    public String getRcs_no_must_sell_itm() {
        return rcs_no_must_sell_itm;
    }

    public void setRcs_no_must_sell_itm(String rcs_no_must_sell_itm) {
        this.rcs_no_must_sell_itm = rcs_no_must_sell_itm;
    }

    String rcs_no_must_sell_itm;

    public String getRcs_MinInvoiceValue() {
        return rcs_MinInvoiceValue;
    }

    public void setRcs_MinInvoiceValue(String rcs_MinInvoiceValue) {
        this.rcs_MinInvoiceValue = rcs_MinInvoiceValue;
    }

    String rcs_MinInvoiceValue;

    public String getARManual() {
        return ARManual;
    }

    public void setARManual(String setARManual) {
        this.ARManual = setARManual;
    }

    public String getRcs_CustomerProfileSettings() {
        return rcs_CustomerProfileSettings;
    }

    public void setRcs_CustomerProfileSettings(String rcs_CustomerProfileSettings) {
        this.rcs_CustomerProfileSettings = rcs_CustomerProfileSettings;
    }

    String rcs_CustomerProfileSettings;

    public String getRcs_AssetFeatures() {
        return rcs_AssetFeatures;
    }

    public void setRcs_AssetFeatures(String rcs_AssetFeatures) {
        this.rcs_AssetFeatures = rcs_AssetFeatures;
    }

    public String getRcs_EnableAsset() {
        return rcs_EnableAsset;
    }

    public void setRcs_EnableAsset(String rcs_EnableAsset) {
        this.rcs_EnableAsset = rcs_EnableAsset;
    }

    String rcs_AssetFeatures;
    String rcs_EnableAsset;

    public String getNegativeInvoiceAmt() {
        return NegativeInvoiceAmt;
    }

    public void setNegativeInvoiceAmt(String negativeInvoiceAmt) {
        NegativeInvoiceAmt = negativeInvoiceAmt;
    }

    public String getEnableInsight() {
        return EnableInsight;
    }

    public void setEnableInsight(String enableInsight) {
        EnableInsight = enableInsight;
    }

    private String EnableInsight;

    public String getIsFS() {
        return IsFS;
    }

    public void setIsFS(String isFS) {
        IsFS = isFS;
    }

    public String getRcs_FSFeatures() {
        return rcs_FSFeatures;
    }

    public void setRcs_FSFeatures(String rcs_FSFeatures) {
        this.rcs_FSFeatures = rcs_FSFeatures;
    }

    private String GroupName,isaltinvreq,paymentModes,GRSettings,BRSettings;

    public String getBRSettings() {
        return BRSettings;
    }

    public void setBRSettings(String BRSettings) {
        this.BRSettings = BRSettings;
    }

    public String getGRSettings() {
        return GRSettings;
    }

    public void setGRSettings(String GRSettings) {
        this.GRSettings = GRSettings;
    }

    public String getPaymentModes() {
        return paymentModes;
    }

    public void setPaymentModes(String paymentModes) {
        this.paymentModes = paymentModes;
    }

    public String getIsaltinvreq() {
        return isaltinvreq;
    }

    public void setIsaltinvreq(String isaltinvreq) {
        this.isaltinvreq = isaltinvreq;
    }


    public String getFGSeperate() {
        return FGSeperate;
    }

    public void setFGSeperate(String FGSeperate) {
        this.FGSeperate = FGSeperate;
    }


    public String getAlternateGroupCode() {
        return AlternateGroupCode;
    }

    public void setAlternateGroupCode(String alternateGroupCode) {
        AlternateGroupCode = alternateGroupCode;
    }

    private String AlternateGroupCode;

    public String getGroupCode() {
        return GroupCode;
    }

    public void setGroupCode(String groupCode) {
        GroupCode = groupCode;
    }

    public String getGroupName() {
        return GroupName;
    }

    public void setGroupName(String groupName) {
        GroupName = groupName;
    }

    public String getCat_NAME() {
        return cat_NAME;
    }

    public void setCat_NAME(String cat_NAME) {
        this.cat_NAME = cat_NAME;
    }

    public String getEnableSuggOrder() {
        return EnableSuggOrder;
    }

    public void setEnableSuggOrder(String enableSuggOrder) {
        EnableSuggOrder = enableSuggOrder;
    }

    private String EnableSuggOrder,EnableOrderSign,EnableSalesSign;

    public String getEnableOrderSign() {
        return EnableOrderSign;
    }

    public void setEnableOrderSign(String enableOrderSign) {
        EnableOrderSign = enableOrderSign;
    }

    public String getEnableSalesSign() {
        return EnableSalesSign;
    }

    public void setEnableSalesSign(String enableSalesSign) {
        EnableSalesSign = enableSalesSign;
    }

    private String CustCategoryType;

    public String getCustCategoryType() {
        return CustCategoryType;
    }

    public void setCustCategoryType(String custCategoryType) {
        CustCategoryType = custCategoryType;
    }

    public String getCashPayEnable() {
        return cashPayEnable;
    }

    public void setCashPayEnable(String cashPayEnable) {
        this.cashPayEnable = cashPayEnable;
    }

    private String cus_Name;
    private String cus_Code;
    private String cus_Email,cashPayEnable;
    private String cus_Phone;
    private String cus_Address;
    private String cus_GeoCode;
    private String rcs_TotalCreditLimit;
    private String rcs_UsedCreditLimit;
    private String RouteCustomer;
    private String IsInvoicing;
    private String rcs_rot_ID;
    private String rcs_IsVAT;
    private String IsAR;
    private String IsSalesJob;
    private String rcs_IsMustSellApproval;

    public String getRcs_IsMustSellApproval() {
        return rcs_IsMustSellApproval;
    }

    public void setRcs_IsMustSellApproval(String rcs_IsMustSellApproval) {
        this.rcs_IsMustSellApproval = rcs_IsMustSellApproval;
    }

    public String getIsSalesJob() {
        return IsSalesJob;
    }

    public void setIsSalesJob(String isSalesJob) {
        IsSalesJob = isSalesJob;
    }

    private String IsSalesOrder;
    private String IsMerchandising;
    private String IsInvoicing_Sales;
    private String IsInvoicing_GR;
    private String IsInvoicing_BR;
    private String IsInvoicing_FG;
    private String rcs_VoidEnable;
    private String rcs_EditEnable;
    private String rcs_StockEnable;
    private String rcs_PaymentTerms;
    private String rcs_Signature;
    private String rcs_RoundAmount;
    private String rcs_IsInvoiceDraft;
    private String rcs_IsPrintOut;
    private String transaction_count;
    private Date minDate;
    private String rcs_CusType;
    private String rcs_AvailableCreditLimit;
    private String rcs_CreditDays;
    private String rcs_CustomerShortName;
    private String cus_Whatsapp;
    private String cbr_Path;
    private String isScheduled, cus_type, cus_area, cus_RecaptureGeo,rcs_SelectionType,rcs_OnCallFeatures;
    private String rcs_IsSignatureInvoice;
    private String rcs_IsRemarkInvoice;
    private String rcs_IsSignatureAR;
    private String rcs_IsRemarkAR;
    private String rcs_IsRemarkOrderReq;
    private String rcs_FencingRadius;
    private String visit_seqNo;
    private String rcs_NoOfInvoice;
    private int pKey;
    private String used_order_credit_amt,used_sales_credit_amt;
    private String IsAdvPayment;
    private String rcs_MerchFeatures;

    public String getOrderMinValue() {
        return OrderMinValue;
    }

    public void setOrderMinValue(String orderMinValue) {
        OrderMinValue = orderMinValue;
    }

    String OrderMinValue;

    public String getIsAdvPayment() {
        return IsAdvPayment;
    }

    public void setIsAdvPayment(String isAdvPayment) {
        IsAdvPayment = isAdvPayment;
    }

    public String getRcs_MerchFeatures() {
        return rcs_MerchFeatures;
    }

    public void setRcs_MerchFeatures(String rcs_MerchFeatures) {
        this.rcs_MerchFeatures = rcs_MerchFeatures;
    }

    public String getUsed_order_credit_amt() {
        return used_order_credit_amt;
    }

    public void setUsed_order_credit_amt(String used_order_credit_amt) {
        this.used_order_credit_amt = used_order_credit_amt;
    }

    public String getUsed_sales_credit_amt() {
        return used_sales_credit_amt;
    }

    public void setUsed_sales_credit_amt(String used_sales_credit_amt) {
        this.used_sales_credit_amt = used_sales_credit_amt;
    }

    private String is_order_promo,cus_enforce_customerselection,cus_enforce_void;
    private String date;
    private String fg_exemption,cash_pay_enable;

    public String getFg_exemption() {
        return fg_exemption;
    }

    public void setFg_exemption(String fg_exemption) {
        this.fg_exemption = fg_exemption;
    }

    public String getCash_pay_enable() {
        return cash_pay_enable;
    }

    public void setCash_pay_enable(String cash_pay_enable) {
        this.cash_pay_enable = cash_pay_enable;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCus_enforce_customerselection() {
        return cus_enforce_customerselection;
    }

    public void setCus_enforce_customerselection(String cus_enforce_customerselection) {
        this.cus_enforce_customerselection = cus_enforce_customerselection;
    }

    public String getCus_enforce_void() {
        return cus_enforce_void;
    }

    public void setCus_enforce_void(String cus_enforce_void) {
        this.cus_enforce_void = cus_enforce_void;
    }

    private String cusArabicArea,cusTypeArabic,cusNameArabic,cusAddressArabic,cusShortName;

    public String getCusNameArabic() {
        return cusNameArabic;
    }

    public void setCusNameArabic(String cusNameArabic) {
        this.cusNameArabic = cusNameArabic;
    }

    public String getCusAddressArabic() {
        return cusAddressArabic;
    }

    public void setCusAddressArabic(String cusAddressArabic) {
        this.cusAddressArabic = cusAddressArabic;
    }

    public String getCusShortName() {
        return cusShortName;
    }

    public void setCusShortName(String cusShortName) {
        this.cusShortName = cusShortName;
    }

    public String getCusArabicArea() {
        return cusArabicArea;
    }

    public void setCusArabicArea(String cusArabicArea) {
        this.cusArabicArea = cusArabicArea;
    }

    public String getCusTypeArabic() {
        return cusTypeArabic;
    }

    public void setCusTypeArabic(String cusTypeArabic) {
        this.cusTypeArabic = cusTypeArabic;
    }

    public String getRcs_NoOfInvoice() {
        return rcs_NoOfInvoice;
    }

    public void setRcs_NoOfInvoice(String rcs_NoOfInvoice) {
        this.rcs_NoOfInvoice = rcs_NoOfInvoice;
    }

    public String getCus_hold() {
        return cus_hold;
    }

    public void setCus_hold(String cus_hold) {
        this.cus_hold = cus_hold;
    }

    private String cus_hold ;

    private String exitStatus;

    public String getExitStatus() {
        return exitStatus;
    }

    public void setExitStatus(String exitStatus) {
        this.exitStatus = exitStatus;
    }

    public String getCbr_Path() {
        return cbr_Path;
    }

    public void setCbr_Path(String cbr_Path) {
        this.cbr_Path = cbr_Path;
    }

    public String getRcs_IsSignatureInvoice() {
        return rcs_IsSignatureInvoice;
    }

    public void setRcs_IsSignatureInvoice(String rcs_IsSignatureInvoice) {
        this.rcs_IsSignatureInvoice = rcs_IsSignatureInvoice;
    }

    public String getRcs_IsRemarkInvoice() {
        return rcs_IsRemarkInvoice;
    }

    public void setRcs_IsRemarkInvoice(String rcs_IsRemarkInvoice) {
        this.rcs_IsRemarkInvoice = rcs_IsRemarkInvoice;
    }

    public String getRcs_IsSignatureAR() {
        return rcs_IsSignatureAR;
    }

    public void setRcs_IsSignatureAR(String rcs_IsSignatureAR) {
        this.rcs_IsSignatureAR = rcs_IsSignatureAR;
    }

    public String getRcs_IsRemarkAR() {
        return rcs_IsRemarkAR;
    }

    public void setRcs_IsRemarkAR(String rcs_IsRemarkAR) {
        this.rcs_IsRemarkAR = rcs_IsRemarkAR;
    }

    public String getRcs_IsRemarkOrderReq() {
        return rcs_IsRemarkOrderReq;
    }

    public void setRcs_IsRemarkOrderReq(String rcs_IsRemarkOrderReq) {
        this.rcs_IsRemarkOrderReq = rcs_IsRemarkOrderReq;
    }

    public String getCus_Whatsapp() {
        return cus_Whatsapp;
    }

    public void setCus_Whatsapp(String cus_Whatsapp) {
        this.cus_Whatsapp = cus_Whatsapp;
    }

    public String getRcs_CustomerShortName() {
        return rcs_CustomerShortName;
    }

    public void setRcs_CustomerShortName(String rcs_CustomerShortName) {
        this.rcs_CustomerShortName = rcs_CustomerShortName;
    }

    public String getRcs_CusType() {
        return rcs_CusType;
    }

    public void setRcs_CusType(String rcs_CusType) {
        this.rcs_CusType = rcs_CusType;
    }

    public String getRcs_AvailableCreditLimit() {
        return rcs_AvailableCreditLimit;
    }

    public void setRcs_AvailableCreditLimit(String rcs_AvailableCreditLimit) {
        this.rcs_AvailableCreditLimit = rcs_AvailableCreditLimit;
    }

    public String getRcs_CreditDays() {
        return rcs_CreditDays;
    }

    public void setRcs_CreditDays(String rcs_CreditDays) {
        this.rcs_CreditDays = rcs_CreditDays;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCus_ID() {
        return cus_ID;
    }

    public void setCus_ID(String cus_ID) {
        this.cus_ID = cus_ID;
    }

    public String getCus_Name() {
        return cus_Name;
    }

    public void setCus_Name(String cus_Name) {
        this.cus_Name = cus_Name;
    }

    public String getCus_Code() {
        return cus_Code;
    }

    public void setCus_Code(String cus_Code) {
        this.cus_Code = cus_Code;
    }

    public String getCus_Email() {
        return cus_Email;
    }

    public void setCus_Email(String cus_Email) {
        this.cus_Email = cus_Email;
    }

    public String getCus_Phone() {
        return cus_Phone;
    }

    public void setCus_Phone(String cus_Phone) {
        this.cus_Phone = cus_Phone;
    }

    public String getCus_Address() {
        return cus_Address;
    }

    public void setCus_Address(String cus_Address) {
        this.cus_Address = cus_Address;
    }

    public String getCus_GeoCode() {
        return cus_GeoCode;
    }

    public void setCus_GeoCode(String cus_GeoCode) {
        this.cus_GeoCode = cus_GeoCode;
    }

    public String getRcs_TotalCreditLimit() {
        return rcs_TotalCreditLimit;
    }

    public void setRcs_TotalCreditLimit(String rcs_TotalCreditLimit) {
        this.rcs_TotalCreditLimit = rcs_TotalCreditLimit;
    }

    public String getRcs_UsedCreditLimit() {
        return rcs_UsedCreditLimit;
    }

    public void setRcs_UsedCreditLimit(String rcs_UsedCreditLimit) {
        this.rcs_UsedCreditLimit = rcs_UsedCreditLimit;
    }

    public String getRouteCustomer() {
        return RouteCustomer;
    }

    public void setRouteCustomer(String routeCustomer) {
        RouteCustomer = routeCustomer;
    }

    public String getIsInvoicing() {
        return IsInvoicing;
    }

    public void setIsInvoicing(String isInvoicing) {
        IsInvoicing = isInvoicing;
    }

    public String getRcs_rot_ID() {
        return rcs_rot_ID;
    }

    public void setRcs_rot_ID(String rcs_rot_ID) {
        this.rcs_rot_ID = rcs_rot_ID;
    }

    public String getRcs_IsVAT() {
        return rcs_IsVAT;
    }

    public void setRcs_IsVAT(String rcs_IsVAT) {
        this.rcs_IsVAT = rcs_IsVAT;
    }

    public String getIsAR() {
        return IsAR;
    }

    public void setIsAR(String isAR) {
        IsAR = isAR;
    }

    public String getIsSalesOrder() {
        return IsSalesOrder;
    }

    public void setIsSalesOrder(String isSalesOrder) {
        IsSalesOrder = isSalesOrder;
    }

    public String getIsMerchandising() {
        return IsMerchandising;
    }

    public void setIsMerchandising(String isMerchandising) {
        IsMerchandising = isMerchandising;
    }

    public String getIsInvoicing_Sales() {
        return IsInvoicing_Sales;
    }

    public void setIsInvoicing_Sales(String isInvoicing_Sales) {
        IsInvoicing_Sales = isInvoicing_Sales;
    }

    public String getIsInvoicing_GR() {
        return IsInvoicing_GR;
    }

    public void setIsInvoicing_GR(String isInvoicing_GR) {
        IsInvoicing_GR = isInvoicing_GR;
    }

    public String getIsInvoicing_BR() {
        return IsInvoicing_BR;
    }

    public void setIsInvoicing_BR(String isInvoicing_BR) {
        IsInvoicing_BR = isInvoicing_BR;
    }

    public String getIsInvoicing_FG() {
        return IsInvoicing_FG;
    }

    public void setIsInvoicing_FG(String isInvoicing_FG) {
        IsInvoicing_FG = isInvoicing_FG;
    }

    public String getRcs_VoidEnable() {
        return rcs_VoidEnable;
    }

    public void setRcs_VoidEnable(String rcs_VoidEnable) {
        this.rcs_VoidEnable = rcs_VoidEnable;
    }

    public String getRcs_EditEnable() {
        return rcs_EditEnable;
    }

    public void setRcs_EditEnable(String rcs_EditEnable) {
        this.rcs_EditEnable = rcs_EditEnable;
    }

    public String getRcs_StockEnable() {
        return rcs_StockEnable;
    }

    public void setRcs_StockEnable(String rcs_StockEnable) {
        this.rcs_StockEnable = rcs_StockEnable;
    }

    public String getRcs_PaymentTerms() {
        return rcs_PaymentTerms;
    }

    public void setRcs_PaymentTerms(String rcs_PaymentTerms) {
        this.rcs_PaymentTerms = rcs_PaymentTerms;
    }

    public String getRcs_Signature() {
        return rcs_Signature;
    }

    public void setRcs_Signature(String rcs_Signature) {
        this.rcs_Signature = rcs_Signature;
    }

    public String getRcs_RoundAmount() {
        return rcs_RoundAmount;
    }

    public void setRcs_RoundAmount(String rcs_RoundAmount) {
        this.rcs_RoundAmount = rcs_RoundAmount;
    }

    public String getRcs_IsInvoiceDraft() {
        return rcs_IsInvoiceDraft;
    }

    public void setRcs_IsInvoiceDraft(String rcs_IsInvoiceDraft) {
        this.rcs_IsInvoiceDraft = rcs_IsInvoiceDraft;
    }

    public String getRcs_IsPrintOut() {
        return rcs_IsPrintOut;
    }

    public void setRcs_IsPrintOut(String rcs_IsPrintOut) {
        this.rcs_IsPrintOut = rcs_IsPrintOut;
    }

    public String getTransaction_count() {
        return transaction_count;
    }

    public void setTransaction_count(String transaction_count) {
        this.transaction_count = transaction_count;
    }

    public Date getMinDate() {
        return minDate;
    }

    public void setMinDate(Date minDate) {
        this.minDate = minDate;
    }

    public String getIsScheduled() {
        return isScheduled;
    }

    public void setIsScheduled(String isScheduled) {
        this.isScheduled = isScheduled;
    }

    public String getCus_type() {
        return cus_type;
    }

    public void setCus_type(String cus_type) {
        this.cus_type = cus_type;
    }

    public String getCus_area() {
        return cus_area;
    }

    public void setCus_area(String cus_area) {
        this.cus_area = cus_area;
    }

    public String getCus_RecaptureGeo() {
        return cus_RecaptureGeo;
    }

    public void setCus_RecaptureGeo(String cus_RecaptureGeo) {
        this.cus_RecaptureGeo = cus_RecaptureGeo;
    }

    public String getRcs_SelectionType() {
        return rcs_SelectionType;
    }

    public void setRcs_SelectionType(String rcs_SelectionType) {
        this.rcs_SelectionType = rcs_SelectionType;
    }

    public String getRcs_FencingRadius() {
        return rcs_FencingRadius;
    }

    public void setRcs_FencingRadius(String rcs_FencingRadius) {
        this.rcs_FencingRadius = rcs_FencingRadius;
    }

    public String getVisit_seqNo() {
        return visit_seqNo;
    }

    public void setVisit_seqNo(String visit_seqNo) {
        this.visit_seqNo = visit_seqNo;
    }

    public String getRcs_OnCallFeatures() {
        return rcs_OnCallFeatures;
    }

    public void setRcs_OnCallFeatures(String rcs_OnCallFeatures) {
        this.rcs_OnCallFeatures = rcs_OnCallFeatures;
    }
    public String Rcs_Grace_days;

    public String getRcs_Grace_days() {
        return Rcs_Grace_days;
    }

    public void setRcs_Grace_days(String rcs_Grace_days) {
        Rcs_Grace_days = rcs_Grace_days;
    }

    public String getRcs_Grace_Amount() {
        return Rcs_Grace_Amount;
    }

    public void setRcs_Grace_Amount(String rcs_Grace_Amount) {
        Rcs_Grace_Amount = rcs_Grace_Amount;
    }

    public String Rcs_Grace_Amount;

    public String getAR_HC_Rcpt_imgMand() {
        return AR_HC_Rcpt_imgMand;
    }

    public void setAR_HC_Rcpt_imgMand(String AR_HC_Rcpt_imgMand) {
        this.AR_HC_Rcpt_imgMand = AR_HC_Rcpt_imgMand;
    }

    public String AR_HC_Rcpt_imgMand;

    public String getAR_POS_Rcpt_imgMand() {
        return AR_POS_Rcpt_imgMand;
    }

    public void setAR_POS_Rcpt_imgMand(String AR_POS_Rcpt_imgMand) {
        this.AR_POS_Rcpt_imgMand = AR_POS_Rcpt_imgMand;
    }

    public String getAR_OP_Rcpt_imgMand() {
        return AR_OP_Rcpt_imgMand;
    }

    public void setAR_OP_Rcpt_imgMand(String AR_OP_Rcpt_imgMand) {
        this.AR_OP_Rcpt_imgMand = AR_OP_Rcpt_imgMand;
    }

    public String AR_POS_Rcpt_imgMand;
    public String AR_OP_Rcpt_imgMand;

    public String getAR_CH_Rcpt_imgMand() {
        return AR_CH_Rcpt_imgMand;
    }

    public void setAR_CH_Rcpt_imgMand(String AR_CH_Rcpt_imgMand) {
        this.AR_CH_Rcpt_imgMand = AR_CH_Rcpt_imgMand;
    }

    public String AR_CH_Rcpt_imgMand;
    String INV_HCRcpt_img_Mand;

    public String getINV_HCRcpt_img_Mand() {
        return INV_HCRcpt_img_Mand;
    }

    public void setINV_HCRcpt_img_Mand(String INV_HCRcpt_img_Mand) {
        this.INV_HCRcpt_img_Mand = INV_HCRcpt_img_Mand;
    }

    public String getINV_POSRcpt_img_Mand() {
        return INV_POSRcpt_img_Mand;
    }

    public void setINV_POSRcpt_img_Mand(String INV_POSRcpt_img_Mand) {
        this.INV_POSRcpt_img_Mand = INV_POSRcpt_img_Mand;
    }

    String INV_POSRcpt_img_Mand;

    public String getINV_OPRcpt_img_Mand() {
        return INV_OPRcpt_img_Mand;
    }

    public void setINV_OPRcpt_img_Mand(String INV_OPRcpt_img_Mand) {
        this.INV_OPRcpt_img_Mand = INV_OPRcpt_img_Mand;
    }

    String INV_OPRcpt_img_Mand;

    public String getCsh_TRN() {
        return csh_TRN;
    }

    public void setCsh_TRN(String csh_TRN) {
        this.csh_TRN = csh_TRN;
    }

    String csh_TRN;

    public String getRcs_VoidEnableInsightCustomer() {
        return rcs_VoidEnableInsightCustomer;
    }

    public void setRcs_VoidEnableInsightCustomer(String rcs_VoidEnableInsightCustomer) {
        this.rcs_VoidEnableInsightCustomer = rcs_VoidEnableInsightCustomer;
    }

    String rcs_VoidEnableInsightCustomer;

    public String getRcs_InsightCustomerSettings() {
        return rcs_InsightCustomerSettings;
    }

    public void setRcs_InsightCustomerSettings(String rcs_InsightCustomerSettings) {
        this.rcs_InsightCustomerSettings = rcs_InsightCustomerSettings;
    }

    String rcs_InsightCustomerSettings;
    String RCS_IsAttachmentsAR;
    String RCS_IsAttachmentsOrder;

    public String getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        ExpiryDate = expiryDate;
    }

    public String getRCS_IsAttachmentsAR() {
        return RCS_IsAttachmentsAR;
    }

    public void setRCS_IsAttachmentsAR(String RCS_IsAttachmentsAR) {
        this.RCS_IsAttachmentsAR = RCS_IsAttachmentsAR;
    }

    public String getRCS_IsAttachmentsOrder() {
        return RCS_IsAttachmentsOrder;
    }

    public void setRCS_IsAttachmentsOrder(String RCS_IsAttachmentsOrder) {
        this.RCS_IsAttachmentsOrder = RCS_IsAttachmentsOrder;
    }

    public String getRCS_IsAttachmentsInvoice() {
        return RCS_IsAttachmentsInvoice;
    }

    public void setRCS_IsAttachmentsInvoice(String RCS_IsAttachmentsInvoice) {
        this.RCS_IsAttachmentsInvoice = RCS_IsAttachmentsInvoice;
    }

    String RCS_IsAttachmentsInvoice;

    public String getRcs_ArPaymodes() {
        return rcs_ArPaymodes;
    }

    public void setRcs_ArPaymodes(String rcs_ArPaymodes) {
        this.rcs_ArPaymodes = rcs_ArPaymodes;
    }

    String rcs_ArPaymodes;

    public String getRcs_CouponPayMode() {
        return rcs_CouponPayMode;
    }

    public void setRcs_CouponPayMode(String rcs_CouponPayMode) {
        this.rcs_CouponPayMode = rcs_CouponPayMode;
    }

    String rcs_CouponPayMode;

    public String getRcs_EnableFreeSampleOrderApproval() {
        return rcs_EnableFreeSampleOrderApproval;
    }

    public void setRcs_EnableFreeSampleOrderApproval(String rcs_EnableFreeSampleOrderApproval) {
        this.rcs_EnableFreeSampleOrderApproval = rcs_EnableFreeSampleOrderApproval;
    }

    String rcs_EnableFreeSampleOrderApproval;

    public String getIs_BottleReturn() {
        return is_BottleReturn;
    }

    public void setIs_BottleReturn(String is_BottleReturn) {
        this.is_BottleReturn = is_BottleReturn;
    }

    String is_BottleReturn;

    public String getRcs_AutoAllctnCouponRedeem() {
        return rcs_AutoAllctnCouponRedeem;
    }

    public void setRcs_AutoAllctnCouponRedeem(String rcs_AutoAllctnCouponRedeem) {
        this.rcs_AutoAllctnCouponRedeem = rcs_AutoAllctnCouponRedeem;
    }

    String rcs_AutoAllctnCouponRedeem;
    public String getCsh_id() {
        return csh_id;
    }

    public void setCsh_id(String csh_id) {
        this.csh_id = csh_id;
    }

    String csh_id;

    public String getRcs_EnableOfflineActions() {
        return rcs_EnableOfflineActions;
    }

    public void setRcs_EnableOfflineActions(String rcs_EnableOfflineActions) {
        this.rcs_EnableOfflineActions = rcs_EnableOfflineActions;
    }

    String rcs_EnableOfflineActions;

}