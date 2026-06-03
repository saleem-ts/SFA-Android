package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import java.util.ArrayList;

public class OffTakeSalesDetailDataModel {

    String headerId,itemId,caseQty,caseUom,pieceQty,pieceUom,totalQty,itemName,upc;
    String HuomName,LuomName,currentHqty,currentLqty,currentLuom,currentHuom,currentHupc,currentLupc;
    private int index;
    private String catId;
    private String subCatId;

    public String getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    private String transaction_id;

    public String getWeighingItem() {
        return weighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        this.weighingItem = weighingItem;
    }

    private String weighingItem;
    private int pKey;
    private String type;
    private String odd_SubTotal;
    private String odd_VATPercent;
    private String odd_VATAmount;
    String hUomName,lUomName;
    String HuomQty,LuomQty,Huomname,Luomname,H_van_stock,L_van_stock,StockQty,H_total_qty,L_total_qty;
    private String prd_brd_id;

    public String getH_total_qty() {
        return H_total_qty;
    }

    public void setH_total_qty(String h_total_qty) {
        H_total_qty = h_total_qty;
    }

    public String getL_total_qty() {
        return L_total_qty;
    }

    public void setL_total_qty(String l_total_qty) {
        L_total_qty = l_total_qty;
    }

    public String getH_van_stock() {
        return H_van_stock;
    }

    public void setH_van_stock(String h_van_stock) {
        H_van_stock = h_van_stock;
    }

    public String getL_van_stock() {
        return L_van_stock;
    }

    public void setL_van_stock(String l_van_stock) {
        L_van_stock = l_van_stock;
    }

    public String getStockQty() {
        return StockQty;
    }

    public void setStockQty(String stockQty) {
        StockQty = stockQty;
    }

    public String getPrd_brd_id() {
        return prd_brd_id;
    }

    public void setPrd_brd_id(String prd_brd_id) {
        this.prd_brd_id = prd_brd_id;
    }

    public String getHuomQty() {
        return HuomQty;
    }

    public void setHuomQty(String huomQty) {
        HuomQty = huomQty;
    }

    public String getLuomQty() {
        return LuomQty;
    }

    public void setLuomQty(String luomQty) {
        LuomQty = luomQty;
    }

    public String getHuomname() {
        return Huomname;
    }

    public void setHuomname(String huomname) {
        Huomname = huomname;
    }

    public String getLuomname() {
        return Luomname;
    }

    public void setLuomname(String luomname) {
        Luomname = luomname;
    }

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

    public String getHuomName() {
        return HuomName;
    }

    public void setHuomName(String huomName) {
        HuomName = huomName;
    }

    public String getLuomName() {
        return LuomName;
    }

    public void setLuomName(String luomName) {
        LuomName = luomName;
    }

    public String getCurrentHqty() {
        return currentHqty;
    }

    public void setCurrentHqty(String currentHqty) {
        this.currentHqty = currentHqty;
    }

    public String getCurrentLqty() {
        return currentLqty;
    }

    public void setCurrentLqty(String currentLqty) {
        this.currentLqty = currentLqty;
    }

    public String getCurrentLuom() {
        return currentLuom;
    }

    public void setCurrentLuom(String currentLuom) {
        this.currentLuom = currentLuom;
    }

    public String getCurrentHuom() {
        return currentHuom;
    }

    public void setCurrentHuom(String currentHuom) {
        this.currentHuom = currentHuom;
    }

    public String getCurrentHupc() {
        return currentHupc;
    }

    public void setCurrentHupc(String currentHupc) {
        this.currentHupc = currentHupc;
    }

    public String getCurrentLupc() {
        return currentLupc;
    }

    public void setCurrentLupc(String currentLupc) {
        this.currentLupc = currentLupc;
    }

    private String odd_Discount;
    private String odd_GrandTotal;
    private String odd_TransType;
    private String prd_nameArabic;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    private String selectedHigherUom;
    private String selectedLowerUom;
    private String HigherUpc;
    private String LowerUpc;
    private String h_uom_id;
    private String itemCode;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getCaseUom() {
        return caseUom;
    }

    public void setCaseUom(String caseUom) {
        this.caseUom = caseUom;
    }

    public String getPieceUom() {
        return pieceUom;
    }

    public void setPieceUom(String pieceUom) {
        this.pieceUom = pieceUom;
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

    private String l_uom_id;

    public int getpKey() {
        return pKey;
    }

    public void setpKey(int pKey) {
        this.pKey = pKey;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getPrd_nameArabic() {
        return prd_nameArabic;
    }

    public void setPrd_nameArabic(String prd_nameArabic) {
        this.prd_nameArabic = prd_nameArabic;
    }

    public ArrayList<SpinnerDataModelUOM> getUomList() {
        return uomList;
    }

    public void setUomList(ArrayList<SpinnerDataModelUOM> uomList) {
        this.uomList = uomList;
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

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    private String price;
    private String casePrice;
    private String piecePrice;
    private String lineTotal;
    private String Odd_TotalQty;
    private String cat_name, sub_cat_name;
    private String qty;
    private String reqQty;
    private String datetime;
    private int sortOrder;

    public String getArabicItemName() {
        return arabicItemName;
    }

    public void setArabicItemName(String arabicItemName) {
        this.arabicItemName = arabicItemName;
    }

    private String arabicItemName;

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getSubCatId() {
        return subCatId;
    }

    public void setSubCatId(String subCatId) {
        this.subCatId = subCatId;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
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

    public String getTotalQty() {
        return totalQty;
    }

    public void setTotalQty(String totalQty) {
        this.totalQty = totalQty;
    }
}
