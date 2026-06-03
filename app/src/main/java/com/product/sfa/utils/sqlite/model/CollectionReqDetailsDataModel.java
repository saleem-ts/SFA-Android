package com.product.sfa.utils.sqlite.model;

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class CollectionReqDetailsDataModel {
    public String getApprovalHeaderId() {
        return ApprovalHeaderId;
    }

    public void setApprovalHeaderId(String approvalHeaderId) {
        ApprovalHeaderId = approvalHeaderId;
    }

    String ApprovalHeaderId;
    private int pKey;
    private String type;

    public String getPrdID() {
        return prdID;
    }

    public void setPrdID(String prdID) {
        this.prdID = prdID;
    }

    private String prdID,BaseUom,StockQty;
    private String odd_SubTotal;

    public String getBaseUom() {
        return BaseUom;
    }

    public void setBaseUom(String baseUom) {
        BaseUom = baseUom;
    }

    public String getStockQty() {
        return StockQty;
    }

    public void setStockQty(String stockQty) {
        StockQty = stockQty;
    }

    private String odd_VATPercent;
    private String odd_VATAmount;
    private String odd_Discount;
    private String odd_GrandTotal;
    private String odd_TransType;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;
    private String is_mus_sell_item;
    private String OddHuom;
    private String OddHprice,discPercentage;
    private String higherSpclPriceId;
    private String lowerSpclPriceId;
    private String isPromo;

    public String getHeaderID() {
        return headerID;
    }

    public void setHeaderID(String headerID) {
        this.headerID = headerID;
    }

    private String headerID;

    public String getIsPromo() {
        return isPromo;
    }

    public void setIsPromo(String isPromo) {
        this.isPromo = isPromo;
    }

    public String getHigherSpclPriceId() {
        return higherSpclPriceId;
    }

    public void setHigherSpclPriceId(String higherSpclPriceId) {
        this.higherSpclPriceId = higherSpclPriceId;
    }

    public String getLowerSpclPriceId() {
        return lowerSpclPriceId;
    }

    public void setLowerSpclPriceId(String lowerSpclPriceId) {
        this.lowerSpclPriceId = lowerSpclPriceId;
    }

    public String getAppStatus() {
        return AppStatus;
    }

    public String getDiscPercentage() {
        return discPercentage;
    }

    public void setDiscPercentage(String discPercentage) {
        this.discPercentage = discPercentage;
    }

    public void setAppStatus(String appStatus) {
        AppStatus = appStatus;
    }

    String AppStatus;

    public String getApproval_status() {
        return approval_status;
    }

    public void setApproval_status(String approval_status) {
        this.approval_status = approval_status;
    }

    String approval_status;

    public String getOddHprice() {
        return OddHprice;
    }

    public void setOddHprice(String oddHprice) {
        OddHprice = oddHprice;
    }

    public String getOddLprice() {
        return OddLprice;
    }

    public void setOddLprice(String oddLprice) {
        OddLprice = oddLprice;
    }



    private String OddLprice;

    public String getOddHqty() {
        return OddHqty;
    }

    public void setOddHqty(String oddHqty) {
        OddHqty = oddHqty;
    }

    public String getOddLqty() {
        return OddLqty;
    }

    public void setOddLqty(String oddLqty) {
        OddLqty = oddLqty;
    }

    private String OddHqty;
    private String OddLqty;

    public String getOddHuom() {
        return OddHuom;
    }

    public void setOddHuom(String oddHuom) {
        OddHuom = oddHuom;
    }

    public String getOddLuom() {
        return OddLuom;
    }

    public void setOddLuom(String oddLuom) {
        OddLuom = oddLuom;
    }

    private String OddLuom;

    public String getOrderId() {
        return OrderId;
    }

    public void setOrderId(String orderId) {
        OrderId = orderId;
    }

    private String OrderId;

    public String getH_uom_name() {
        return H_uom_name;
    }

    public void setH_uom_name(String h_uom_name) {
        H_uom_name = h_uom_name;
    }

    public String getL_uom_name() {
        return L_uom_name;
    }

    public void setL_uom_name(String l_uom_name) {
        L_uom_name = l_uom_name;
    }

    String hUomName,lUomName,H_uom_name,L_uom_name;

    public String gethUomName() {
        return hUomName;
    }

    public void sethUomName(String hUomName) {
        this.hUomName = hUomName;
    }

    public String getlUomName() {
        return lUomName;
    }

    public void setlUomName(String lUomName) {
        this.lUomName = lUomName;
    }

    private String priceChangeStatus;
    private String isPriceChange;String reasonId;
    byte[] item_img;

    public byte[] getItem_img() {
        return item_img;
    }

    public void setItem_img(byte[] item_img) {
        this.item_img = item_img;
    }

    public String getReasonId() {
        return reasonId;
    }

    public void setReasonId(String reasonId) {
        this.reasonId = reasonId;
    }

    public String getIsPriceChange() {
        return isPriceChange;
    }

    public void setIsPriceChange(String isPriceChange) {
        this.isPriceChange = isPriceChange;
    }

    public String getPriceChangeStatus() {
        return priceChangeStatus;
    }

    public void setPriceChangeStatus(String priceChangeStatus) {
        this.priceChangeStatus = priceChangeStatus;
    }

    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    private String is_promotion,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }

    public String getStdCasePiece() {
        return stdCasePiece;
    }

    public void setStdCasePiece(String stdCasePiece) {
        this.stdCasePiece = stdCasePiece;
    }

    public String getStdPiecePrice() {
        return stdPiecePrice;
    }

    public void setStdPiecePrice(String stdPiecePrice) {
        this.stdPiecePrice = stdPiecePrice;
    }

    public String getSellingCasePrice() {
        return sellingCasePrice;
    }

    public void setSellingCasePrice(String sellingCasePrice) {
        this.sellingCasePrice = sellingCasePrice;
    }

    public String getSellingPiecePrice() {
        return sellingPiecePrice;
    }

    public void setSellingPiecePrice(String sellingPiecePrice) {
        this.sellingPiecePrice = sellingPiecePrice;
    }

    private String HigherUpc;
    private String LowerUpc;
    private String prdCode,enableOrderHold;
    private String itmImage,prd_long_Desc,stdCasePiece,stdPiecePrice,sellingCasePrice,sellingPiecePrice,rcs_EnableFrequentlyBoughtItems;

    public String getRcs_EnableFrequentlyBoughtItems() {
        return rcs_EnableFrequentlyBoughtItems;
    }

    public void setRcs_EnableFrequentlyBoughtItems(String rcs_EnableFrequentlyBoughtItems) {
        this.rcs_EnableFrequentlyBoughtItems = rcs_EnableFrequentlyBoughtItems;
    }

    public String getCusId() {
        return cusId;
    }

    public void setCusId(String cusId) {
        this.cusId = cusId;
    }

    private String prd_nameArabicdesc,prd_nameArabic,cusId;

    public String getPrd_nameArabicdesc() {
        return prd_nameArabicdesc;
    }

    public void setPrd_nameArabicdesc(String prd_nameArabicdesc) {
        this.prd_nameArabicdesc = prd_nameArabicdesc;
    }

    public String getItmImage() {
        return itmImage;
    }

    public void setItmImage(String itmImage) {
        this.itmImage = itmImage;
    }

    public String getPrd_long_Desc() {
        return prd_long_Desc;
    }

    public void setPrd_long_Desc(String prd_long_Desc) {
        this.prd_long_Desc = prd_long_Desc;
    }

    public String getEnableOrderHold() {
        return enableOrderHold;
    }

    public void setEnableOrderHold(String enableOrderHold) {
        this.enableOrderHold = enableOrderHold;
    }

    public String getPrdCode() {
        return prdCode;
    }

    public void setPrdCode(String prdCode) {
        this.prdCode = prdCode;
    }

    public String getHigherUpc() {
        return HigherUpc;
    }

    public void setHigherUpc(String higherUpc) {
        HigherUpc = higherUpc;
    }

    public String getLowerUpc() {
        return LowerUpc;
    }

    public void setLowerUpc(String lowerUpc) {
        LowerUpc = lowerUpc;
    }

    public String getSelectedHigherUom() {
        return selectedHigherUom;
    }

    public void setSelectedHigherUom(String selectedHigherUom) {
        this.selectedHigherUom = selectedHigherUom;
    }

    public String getSelectedLowerUom() {
        return selectedLowerUom;
    }

    public void setSelectedLowerUom(String selectedLowerUom) {
        this.selectedLowerUom = selectedLowerUom;
    }

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
    }

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
    }

    public String getPrd_nameArabic() {
        return prd_nameArabic;
    }

    public void setPrd_nameArabic(String prd_nameArabic) {
        this.prd_nameArabic = prd_nameArabic;
    }

    public String getOdd_SubTotal() {
        return odd_SubTotal;
    }

    public void setOdd_SubTotal(String odd_SubTotal) {
        this.odd_SubTotal = odd_SubTotal;
    }

    public String getOdd_VATPercent() {
        return odd_VATPercent;
    }

    public void setOdd_VATPercent(String odd_VATPercent) {
        this.odd_VATPercent = odd_VATPercent;
    }

    public String getOdd_VATAmount() {
        return odd_VATAmount;
    }

    public void setOdd_VATAmount(String odd_VATAmount) {
        this.odd_VATAmount = odd_VATAmount;
    }

    public String getOdd_Discount() {
        return odd_Discount;
    }

    public void setOdd_Discount(String odd_Discount) {
        this.odd_Discount = odd_Discount;
    }

    public String getOdd_GrandTotal() {
        return odd_GrandTotal;
    }

    public void setOdd_GrandTotal(String odd_GrandTotal) {
        this.odd_GrandTotal = odd_GrandTotal;
    }

    public String getOdd_TransType() {
        return odd_TransType;
    }

    public void setOdd_TransType(String odd_TransType) {
        this.odd_TransType = odd_TransType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String cld_clr_id;

    private String price;
    private String casePrice;
    private String piecePrice;
    private String upc;
    private String lineTotal;
    private String Odd_TotalQty;
    private String cat_name, sub_cat_name;
    private String qty;
    private String caseQty;
    private String pieceQty;
    private String reqQty;
    private String datetime;
    private String itm_name;
    private int index;
    private int sortOrder;

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    private String vatPercent, decimalCount, currency;

    public String getDecimalCount() {
        return decimalCount;
    }

    public void setDecimalCount(String decimalCount) {
        this.decimalCount = decimalCount;
    }

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getSubCatID() {
        return subCatID;
    }

    public void setSubCatID(String subCatID) {
        this.subCatID = subCatID;
    }

    private String isVatEnabled, catId, subCatID;
    private String cld_itm_id;

    public String getOos_item() {
        return oos_item;
    }

    public void setOos_item(String oos_item) {
        this.oos_item = oos_item;
    }

    private String oos_item;

    private Double discount;

    public Double getVat_amt() {
        return vat_amt;
    }

    public void setVat_amt(Double vat_amt) {
        this.vat_amt = vat_amt;
    }

    private Double vat_amt;

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public String getIsVatEnabled() {
        return isVatEnabled;
    }

    public void setIsVatEnabled(String isVatEnabled) {
        this.isVatEnabled = isVatEnabled;
    }

    public String getVatPercent() {
        return vatPercent;
    }

    public void setVatPercent(String vatPercent) {
        this.vatPercent = vatPercent;
    }

    public String getCat_name() {
        return cat_name;
    }

    public void setCat_name(String cat_name) {
        this.cat_name = cat_name;
    }

    public String getSub_cat_name() {
        return sub_cat_name;
    }

    public void setSub_cat_name(String sub_cat_name) {
        this.sub_cat_name = sub_cat_name;
    }

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getCasePrice() {
        return casePrice;
    }

    public void setCasePrice(String casePrice) {
        this.casePrice = casePrice;
    }

    public String getPiecePrice() {
        return piecePrice;
    }

    public void setPiecePrice(String piecePrice) {
        this.piecePrice = piecePrice;
    }

    public String getCaseQty() {
        return caseQty;
    }

    public void setCaseQty(String caseQty) {
        this.caseQty = caseQty;
    }

    public String getPieceQty() {
        return pieceQty;
    }

    public void setPieceQty(String pieceQty) {
        this.pieceQty = pieceQty;
    }

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getCld_clr_id() {
        return cld_clr_id;
    }

    public void setCld_clr_id(String cld_clr_id) {
        this.cld_clr_id = cld_clr_id;
    }

    public String getCld_itm_id() {
        return cld_itm_id;
    }

    public void setCld_itm_id(String cld_itm_id) {
        this.cld_itm_id = cld_itm_id;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getDatetime() {
        return datetime;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public String getItm_name() {
        return itm_name;
    }

    public void setItm_name(String itm_name) {
        this.itm_name = itm_name;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public String getWeighingItem() {
        return WeighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    String WeighingItem;

    @Override
    public String toString() {
        return "CollectionReqDetailsDataModel{" +
                "pKey=" + pKey +
                ", cld_clr_id='" + cld_clr_id + '\'' +
                ", cld_itm_id='" + cld_itm_id + '\'' +
                ", price='" + price + '\'' +
                ", casePrice='" + casePrice + '\'' +
                ", piecePrice='" + piecePrice + '\'' +
                ", upc='" + upc + '\'' +
                ", lineTotal='" + lineTotal + '\'' +
                ", Odd_TotalQty='" + Odd_TotalQty + '\'' +
                ", cat_name='" + cat_name + '\'' +
                ", sub_cat_name='" + sub_cat_name + '\'' +
                ", qty='" + qty + '\'' +
                ", caseQty='" + caseQty + '\'' +
                ", pieceQty='" + pieceQty + '\'' +
                ", reqQty='" + reqQty + '\'' +
                ", datetime='" + datetime + '\'' +
                ", itm_name='" + itm_name + '\'' +
                ", index=" + index +
                ", sortOrder=" + sortOrder +
                ", vatPercent='" + vatPercent + '\'' +
                ", isVatEnabled='" + isVatEnabled + '\'' +
                '}';
    }
}
