package com.product.sfa.utils.sqlite.model;

public class RecentSalesHomeModel {
    private String salTxnId,salID,salCusId,sldItmId,sldCaseQty,sldPieceQty,spec;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    private String cld_clr_id;
    private String rsn_id;
    private String orderId;
    private String ExpDelSate;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String weighingItem;

    public String getExpDelSate() {
        return ExpDelSate;
    }

    public void setExpDelSate(String expDelSate) {
        ExpDelSate = expDelSate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private String status;

    public String getOrd_huom() {
        return ord_huom;
    }

    public void setOrd_huom(String ord_huom) {
        this.ord_huom = ord_huom;
    }

    public String getOrd_luom() {
        return ord_luom;
    }

    public void setOrd_luom(String ord_luom) {
        this.ord_luom = ord_luom;
    }

    private String ord_huom;
    private String ord_luom;

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    private String itemId;

    public String getOdd_Id() {
        return odd_Id;
    }

    public void setOdd_Id(String odd_Id) {
        this.odd_Id = odd_Id;
    }

    private String odd_Id;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    private String orderNumber;

    public String getRsn_id() {
        return rsn_id;
    }

    public void setRsn_id(String rsn_id) {
        this.rsn_id = rsn_id;
    }

    private String cld_itm_id,prd_image,recentType,ordhqty,ordlqty;

    public String getOrdhqty() {
        return ordhqty;
    }

    public void setOrdhqty(String ordhqty) {
        this.ordhqty = ordhqty;
    }

    public String getOrdlqty() {
        return ordlqty;
    }

    public void setOrdlqty(String ordlqty) {
        this.ordlqty = ordlqty;
    }

    public String getPrd_image() {
        return prd_image;
    }

    public String getRecentType() {
        return recentType;
    }

    public void setRecentType(String recentType) {
        this.recentType = recentType;
    }

    public void setPrd_image(String prd_image) {
        this.prd_image = prd_image;
    }

    private String price;
    private String casePrice;
    private String piecePrice;
    private String upc;
    private String lineTotal;
    private String ord_paymode;
    private String sold_h_uom_id,sold_l_uom_id,sold_h_uom_qty,sold_l_uom_qty;
    private String sale_h_uom_id,sale_l_uom_id,sale_h_uom_qty,sale_l_uom_qty;

    public String getSold_h_uom_id() {
        return sold_h_uom_id;
    }

    public void setSold_h_uom_id(String sold_h_uom_id) {
        this.sold_h_uom_id = sold_h_uom_id;
    }

    public String getSold_l_uom_id() {
        return sold_l_uom_id;
    }

    public void setSold_l_uom_id(String sold_l_uom_id) {
        this.sold_l_uom_id = sold_l_uom_id;
    }

    public String getSold_h_uom_qty() {
        return sold_h_uom_qty;
    }

    public void setSold_h_uom_qty(String sold_h_uom_qty) {
        this.sold_h_uom_qty = sold_h_uom_qty;
    }

    public String getSold_l_uom_qty() {
        return sold_l_uom_qty;
    }

    public void setSold_l_uom_qty(String sold_l_uom_qty) {
        this.sold_l_uom_qty = sold_l_uom_qty;
    }

    public String getSale_h_uom_id() {
        return sale_h_uom_id;
    }

    public void setSale_h_uom_id(String sale_h_uom_id) {
        this.sale_h_uom_id = sale_h_uom_id;
    }

    public String getSale_l_uom_id() {
        return sale_l_uom_id;
    }

    public void setSale_l_uom_id(String sale_l_uom_id) {
        this.sale_l_uom_id = sale_l_uom_id;
    }

    public String getSale_h_uom_qty() {
        return sale_h_uom_qty;
    }

    public void setSale_h_uom_qty(String sale_h_uom_qty) {
        this.sale_h_uom_qty = sale_h_uom_qty;
    }

    public String getSale_l_uom_qty() {
        return sale_l_uom_qty;
    }

    public void setSale_l_uom_qty(String sale_l_uom_qty) {
        this.sale_l_uom_qty = sale_l_uom_qty;
    }

    public String getOrd_paymode() {
        return ord_paymode;
    }

    public void setOrd_paymode(String ord_paymode) {
        this.ord_paymode = ord_paymode;
    }

    private String Odd_TotalQty,catID,subCatId,salesDate,salesTime,itmNameArabic,h_uom_id,l_uom_id,delh_uom_id,dell_uom_id;

    public String getDelh_uom_id() {
        return delh_uom_id;
    }

    public void setDelh_uom_id(String delh_uom_id) {
        this.delh_uom_id = delh_uom_id;
    }

    public String getDell_uom_id() {
        return dell_uom_id;
    }

    public void setDell_uom_id(String dell_uom_id) {
        this.dell_uom_id = dell_uom_id;
    }

    private String OrdDelstatus,CustName,CustCode,transType,orderpaymode;

    public String getOrderpaymode() {
        return orderpaymode;
    }

    public void setOrderpaymode(String orderpaymode) {
        this.orderpaymode = orderpaymode;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getCustCode() {
        return CustCode;
    }

    public void setCustCode(String custCode) {
        CustCode = custCode;
    }

    public String getCustName() {
        return CustName;
    }

    public void setCustName(String custName) {
        CustName = custName;
    }

    public String getOrdDelstatus() {
        return OrdDelstatus;
    }

    public void setOrdDelstatus(String ordDelstatus) {
        OrdDelstatus = ordDelstatus;
    }

    public String getItmNameArabic() {
        return itmNameArabic;
    }

    public void setItmNameArabic(String itmNameArabic) {
        this.itmNameArabic = itmNameArabic;
    }

    public String getH_uom_id() {
        return h_uom_id;
    }

    public void setH_uom_id(String h_uom_id) {
        this.h_uom_id = h_uom_id;
    }

    public String getL_uom_id() {
        return l_uom_id;
    }

    public void setL_uom_id(String l_uom_id) {
        this.l_uom_id = l_uom_id;
    }

    public String getSalesDate() {
        return salesDate;
    }

    public void setSalesDate(String salesDate) {
        this.salesDate = salesDate;
    }

    public String getSalesTime() {
        return salesTime;
    }

    public void setSalesTime(String salesTime) {
        this.salesTime = salesTime;
    }

    public String getCatID() {
        return catID;
    }

    public void setCatID(String catID) {
        this.catID = catID;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    private String cat_name;
    private String sub_cat_name;

    public String getDiscperc() {
        return discperc;
    }

    public void setDiscperc(String discperc) {
        this.discperc = discperc;
    }

    private String discperc;
    private String VatPercent;
    private String Stockquantity;
    private String IsVat;
    private String qty;
    private String subtotal_od;

    public String getSubtotalwo_od() {
        return subtotalwo_od;
    }

    public void setSubtotalwo_od(String subtotalwo_od) {
        this.subtotalwo_od = subtotalwo_od;
    }

    private String subtotalwo_od;
    private String Vatamount_od;

    public String getLpo_number() {
        return lpo_number;
    }

    public void setLpo_number(String lpo_number) {
        this.lpo_number = lpo_number;
    }

    private String lpo_number;

    public String getGrandtotal() {
        return grandtotal;
    }

    public void setGrandtotal(String grandtotal) {
        this.grandtotal = grandtotal;
    }

    private String grandtotal;

    public String getSubtotal_od() {
        return subtotal_od;
    }

    public void setSubtotal_od(String subtotal_od) {
        this.subtotal_od = subtotal_od;
    }

    public String getVatamount_od() {
        return Vatamount_od;
    }

    public void setVatamount_od(String vatamount_od) {
        Vatamount_od = vatamount_od;
    }

    public String getDiscount_od() {
        return Discount_od;
    }

    public void setDiscount_od(String discount_od) {
        Discount_od = discount_od;
    }

    private String Discount_od;

    public String getVatPercent() {
        return VatPercent;
    }

    public void setVatPercent(String vatPercent) {
        VatPercent = vatPercent;
    }

    public String getStockquantity() {
        return Stockquantity;
    }

    public void setStockquantity(String stockquantity) {
        Stockquantity = stockquantity;
    }

    public String getIsVat() {
        return IsVat;
    }

    private String is_mus_sell_item;
    public String getIs_promotion() {
        return is_promotion;
    }

    public void setIs_promotion(String is_promotion) {
        this.is_promotion = is_promotion;
    }

    private String is_promotion;

    public String getIs_mus_sell_item() {
        return is_mus_sell_item;
    }

    public void setIs_mus_sell_item(String is_mus_sell_item) {
        this.is_mus_sell_item = is_mus_sell_item;
    }
    public void setIsVat(String isVat) {
        IsVat = isVat;
    }

    private String caseQty;
    private String pieceQty;
    private String DelcaseQty;
    private String DelpieceQty,h_uom_upc,l_uom_upc;

    public String getH_uom_upc() {
        return h_uom_upc;
    }

    public void setH_uom_upc(String h_uom_upc) {
        this.h_uom_upc = h_uom_upc;
    }

    public String getL_uom_upc() {
        return l_uom_upc;
    }

    public void setL_uom_upc(String l_uom_upc) {
        this.l_uom_upc = l_uom_upc;
    }

    public String getDelcaseQty() {
        return DelcaseQty;
    }

    public void setDelcaseQty(String delcaseQty) {
        DelcaseQty = delcaseQty;
    }

    public String getDelpieceQty() {
        return DelpieceQty;
    }

    public void setDelpieceQty(String delpieceQty) {
        DelpieceQty = delpieceQty;
    }

    private int pKey;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getSalTxnId() {
        return salTxnId;
    }

    public void setSalTxnId(String salTxnId) {
        this.salTxnId = salTxnId;
    }

    public String getSalID() {
        return salID;
    }

    public void setSalID(String salID) {
        this.salID = salID;
    }

    public String getSalCusId() {
        return salCusId;
    }

    public void setSalCusId(String salCusId) {
        this.salCusId = salCusId;
    }

    public String getSldItmId() {
        return sldItmId;
    }

    public void setSldItmId(String sldItmId) {
        this.sldItmId = sldItmId;
    }

    public String getSldCaseQty() {
        return sldCaseQty;
    }

    public void setSldCaseQty(String sldCaseQty) {
        this.sldCaseQty = sldCaseQty;
    }

    public String getSldPieceQty() {
        return sldPieceQty;
    }

    public void setSldPieceQty(String sldPieceQty) {
        this.sldPieceQty = sldPieceQty;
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


    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(String lineTotal) {
        this.lineTotal = lineTotal;
    }

    public String getOdd_TotalQty() {
        return Odd_TotalQty;
    }

    public void setOdd_TotalQty(String odd_TotalQty) {
        Odd_TotalQty = odd_TotalQty;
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

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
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

    public String getReqQty() {
        return reqQty;
    }

    public void setReqQty(String reqQty) {
        this.reqQty = reqQty;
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

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    private String reqQty;
    private String datetime;
    private String itm_name,itm_code;

    public String getItm_code() {
        return itm_code;
    }

    public void setItm_code(String itm_code) {
        this.itm_code = itm_code;
    }

    private int index;
    private int sortOrder;
    private String arabicName;

    public String getArabicName() {
        return arabicName;
    }

    public void setArabicName(String arabicName) {
        this.arabicName = arabicName;
    }
}
