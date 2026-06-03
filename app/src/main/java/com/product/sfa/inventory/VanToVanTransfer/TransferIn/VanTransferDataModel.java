package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

public class VanTransferDataModel {

    private String transferCode , date , time , route ,routeName , status , ItemCode ,ItemID, HUOM , HQty, LUOM, LQty, CsQty, PcQty ;
    private String routeId,headerId ,InOrOut;

    public String getInOrOut() {
        return InOrOut;
    }

    public void setInOrOut(String inOrOut) {
        InOrOut = inOrOut;
    }

    private String  ItemName , HUOMName , LUOMName ,HeaderID, AdjQty;
    private String  LAdjQty ;
    private String  catId;
    private String subCatId;
    String trnOutHUom, trnOutLUom, trnOutHUomQty, trnOutLUomQty;
    String confirmHQty;
    String TrInHuom;
    String TrInLuom;
    String TrInHuomName;
    String TrInLuomName;
    String TrInHQty;
    String TrInLQty;
    String AdjHuom;
    String AdjLuom;
    String AdjHuomName;
    String AdjLuomName;
    String AdjHQty;
    String AdjLQty;
    String CnHuom;
    String CnLuom,WeighingItem;

    public String getWeighingItem() {
        return WeighingItem;
    }

    public void setWeighingItem(String weighingItem) {
        WeighingItem = weighingItem;
    }

    public String getAdjHQty() {
        return AdjHQty;
    }

    public void setAdjHQty(String adjHQty) {
        AdjHQty = adjHQty;
    }

    public String getAdjLQty() {
        return AdjLQty;
    }

    public void setAdjLQty(String adjLQty) {
        AdjLQty = adjLQty;
    }



    public String getTrInHuomName() {
        return TrInHuomName;
    }

    public void setTrInHuomName(String trInHuomName) {
        TrInHuomName = trInHuomName;
    }

    public String getTrInLuomName() {
        return TrInLuomName;
    }

    public void setTrInLuomName(String trInLuomName) {
        TrInLuomName = trInLuomName;
    }

    public String getAdjHuomName() {
        return AdjHuomName;
    }

    public void setAdjHuomName(String adjHuomName) {
        AdjHuomName = adjHuomName;
    }

    public String getAdjLuomName() {
        return AdjLuomName;
    }

    public void setAdjLuomName(String adjLuomName) {
        AdjLuomName = adjLuomName;
    }

    public String getCnHuomName() {
        return CnHuomName;
    }

    public void setCnHuomName(String cnHuomName) {
        CnHuomName = cnHuomName;
    }

    public String getCnLuomName() {
        return CnLuomName;
    }

    public void setCnLuomName(String cnLuomName) {
        CnLuomName = cnLuomName;
    }

    String CnHuomName;
    String CnLuomName;
    String CnHQty;
    String CnLQty;

    public String getTrInHuom() {
        return TrInHuom;
    }

    public void setTrInHuom(String trInHuom) {
        TrInHuom = trInHuom;
    }

    public String getTrInLuom() {
        return TrInLuom;
    }

    public void setTrInLuom(String trInLuom) {
        TrInLuom = trInLuom;
    }

    public String getTrInHQty() {
        return TrInHQty;
    }

    public void setTrInHQty(String trInHQty) {
        TrInHQty = trInHQty;
    }

    public String getTrInLQty() {
        return TrInLQty;
    }

    public void setTrInLQty(String trInLQty) {
        TrInLQty = trInLQty;
    }

    public String getAdjHuom() {
        return AdjHuom;
    }

    public void setAdjHuom(String adjHuom) {
        AdjHuom = adjHuom;
    }

    public String getAdjLuom() {
        return AdjLuom;
    }

    public void setAdjLuom(String adjLuom) {
        AdjLuom = adjLuom;
    }

    public String getCnHuom() {
        return CnHuom;
    }

    public void setCnHuom(String cnHuom) {
        CnHuom = cnHuom;
    }

    public String getCnLuom() {
        return CnLuom;
    }

    public void setCnLuom(String cnLuom) {
        CnLuom = cnLuom;
    }

    public String getCnHQty() {
        return CnHQty;
    }

    public void setCnHQty(String cnHQty) {
        CnHQty = cnHQty;
    }

    public String getCnLQty() {
        return CnLQty;
    }

    public void setCnLQty(String cnLQty) {
        CnLQty = cnLQty;
    }

    public String getTrnOutHUom() {
        return trnOutHUom;
    }

    public void setTrnOutHUom(String trnOutHUom) {
        this.trnOutHUom = trnOutHUom;
    }

    public String getTrnOutLUom() {
        return trnOutLUom;
    }

    public void setTrnOutLUom(String trnOutLUom) {
        this.trnOutLUom = trnOutLUom;
    }

    public String getTrnOutHUomQty() {
        return trnOutHUomQty;
    }

    public void setTrnOutHUomQty(String trnOutHUomQty) {
        this.trnOutHUomQty = trnOutHUomQty;
    }

    public String getTrnOutLUomQty() {
        return trnOutLUomQty;
    }

    public void setTrnOutLUomQty(String trnOutLUomQty) {
        this.trnOutLUomQty = trnOutLUomQty;
    }

    public String getConfirmHQty() {
        return confirmHQty;
    }

    public void setConfirmHQty(String confirmHQty) {
        this.confirmHQty = confirmHQty;
    }

    public String getConfirmLQty() {
        return confirmLQty;
    }

    public void setConfirmLQty(String confirmLQty) {
        this.confirmLQty = confirmLQty;
    }


    String confirmLQty;
    String confirmLUOM,confirmLUomId;
    String confirmHUOM,confirmHUomId;
    String adjHUOM;
    String adjLUOM;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    String spec;

    public String getConfirmLUomId() {
        return confirmLUomId;
    }

    public void setConfirmLUomId(String confirmLUomId) {
        this.confirmLUomId = confirmLUomId;
    }

    public String getConfirmHUomId() {
        return confirmHUomId;
    }

    public void setConfirmHUomId(String confirmHUomId) {
        this.confirmHUomId = confirmHUomId;
    }

    public String getConfirmLUOM() {
        return confirmLUOM;
    }

    public void setConfirmLUOM(String confirmLUOM) {
        this.confirmLUOM = confirmLUOM;
    }

    public String getConfirmHUOM() {
        return confirmHUOM;
    }

    public void setConfirmHUOM(String confirmHUOM) {
        this.confirmHUOM = confirmHUOM;
    }

    public String getAdjHUOM() {
        return adjHUOM;
    }

    public void setAdjHUOM(String adjHUOM) {
        this.adjHUOM = adjHUOM;
    }

    public String getAdjLUOM() {
        return adjLUOM;
    }

    public void setAdjLUOM(String adjLUOM) {
        this.adjLUOM = adjLUOM;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String id ;
    private int index;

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

    public String getPcQty() {
        return PcQty;
    }

    public String getItemCode() {
        return ItemCode;
    }

    public void setItemCode(String itemCode) {
        ItemCode = itemCode;
    }

    public void setPcQty(String pcQty) {
        PcQty = pcQty;
    }

    public String getCsQty() {
        return CsQty;
    }

    public void setCsQty(String csQty) {
        CsQty = csQty;
    }



    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }


    public String getLAdjQty() {
        return LAdjQty;
    }

    public void setLAdjQty(String LAdjQty) {
        this.LAdjQty = LAdjQty;
    }

    public String getAdjQty() {
        return AdjQty;
    }

    public void setAdjQty(String adjQty) {
        AdjQty = adjQty;
    }

    public String getHUOMName() {
        return HUOMName;
    }

    public void setHUOMName(String HUOMName) {
        this.HUOMName = HUOMName;
    }

    public String getLUOMName() {
        return LUOMName;
    }

    public void setLUOMName(String LUOMName) {
        this.LUOMName = LUOMName;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String itemName) {
        ItemName = itemName;
    }

    public String getHeaderID() {
        return HeaderID;
    }

    public void setHeaderID(String headerID) {
        HeaderID = headerID;
    }



    public String getRouteId() {
        return routeId;
    }

    public void setRouteId(String routeId) {
        this.routeId = routeId;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransferCode() {
        return transferCode;
    }

    public void setTransferCode(String transferCode) {
        this.transferCode = transferCode;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getItemID() {
        return ItemID;
    }

    public void setItemID(String itemID) {
        ItemID = itemID;
    }

    public String getHUOM() {
        return HUOM;
    }

    public void setHUOM(String HUOM) {
        this.HUOM = HUOM;
    }

    public String getHQty() {
        return HQty;
    }

    public void setHQty(String HQty) {
        this.HQty = HQty;
    }

    public String getLUOM() {
        return LUOM;
    }

    public void setLUOM(String LUOM) {
        this.LUOM = LUOM;
    }

    public String getLQty() {
        return LQty;
    }

    public void setLQty(String LQty) {
        this.LQty = LQty;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
