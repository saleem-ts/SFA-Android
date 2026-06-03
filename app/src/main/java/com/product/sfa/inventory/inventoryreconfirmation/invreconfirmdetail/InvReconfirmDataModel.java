package com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail;

public class InvReconfirmDataModel {
    public String getExcessOrShortage() {
        return excessOrShortage;
    }

    public void setExcessOrShortage(String excessOrShortage) {
        this.excessOrShortage = excessOrShortage;
    }

    public String getNewlyAdded() {
        return newlyAdded;
    }

    public void setNewlyAdded(String newlyAdded) {
        this.newlyAdded = newlyAdded;
    }

    String itemName;
    String itmId;
    String itemNameArabic;
    String TransferCode;
    String date;
    String time;
    String headerId;
    String excessOrShortage;
    String newlyAdded;
    String Approval_status;

    public String getWeighing_item() {
        return weighing_item;
    }

    public void setWeighing_item(String weighing_item) {
        this.weighing_item = weighing_item;
    }

    String weighing_item;

    public String getPhyQty() {
        return phyQty;
    }

    public void setPhyQty(String phyQty) {
        this.phyQty = phyQty;
    }

    String id,phyQty;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTransId() {
        return transId;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    String transId;

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    String spec;


    public String getApproval_status() {
        return Approval_status;
    }

    public void setApproval_status(String approval_status) {
        Approval_status = approval_status;
    }

    public String getTotalDesc() {
        return totalDesc;
    }

    public void setTotalDesc(String totalDesc) {
        this.totalDesc = totalDesc;
    }

    String totalDesc;

        public String getTransferCode() {
            return TransferCode;
        }

        public void setTransferCode(String transferCode) {
            TransferCode = transferCode;
        }

        public String getItemNameArabic() {
            return itemNameArabic;
        }

        public void setItemNameArabic(String itemNameArabic) {
            this.itemNameArabic = itemNameArabic;
        }

        public String getItmId() {
            return itmId;
        }

        public void setItmId(String itmId) {
            this.itmId = itmId;
        }

        String itemCode, currStkHUom, currStkLUom, currStkHUomQty, currStkLUomQty,Totalpcs;
        String descHUom, descLUom, descHQty, descLQty;
        String phyHUom, phyLUom, phyHQty, phyLQty;
        String index;
        private String trnOut_header_id,catId,subCatId;

    public String getHeaderId() {
        return headerId;
    }

    public void setHeaderId(String headerId) {
        this.headerId = headerId;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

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

        public String getTrnOut_header_id() {
            return trnOut_header_id;
        }

        public void setTrnOut_header_id(String trnOut_header_id) {
            this.trnOut_header_id = trnOut_header_id;
        }

        public String getIndex() {
            return index;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public String getPhyHUom() {
            return phyHUom;
        }

        public void setPhyHUom(String phyHUom) {
            this.phyHUom = phyHUom;
        }

        public String getPhyLUom() {
            return phyLUom;
        }

        public void setPhyLUom(String phyLUom) {
            this.phyLUom = phyLUom;
        }

        public String getPhyHQty() {
            return phyHQty;
        }

        public void setPhyHQty(String phyHQty) {
            this.phyHQty = phyHQty;
        }

        public String getPhyLQty() {
            return phyLQty;
        }

        public void setPhyLQty(String phyLQty) {
            this.phyLQty = phyLQty;
        }

        public String getDescHUom() {
            return descHUom;
        }

        public void setDescHUom(String descHUom) {
            this.descHUom = descHUom;
        }

        public String getDescLUom() {
            return descLUom;
        }

        public void setDescLUom(String descLUom) {
            this.descLUom = descLUom;
        }

        public String getDescHQty() {
            return descHQty;
        }

        public void setDescHQty(String descHQty) {
            this.descHQty = descHQty;
        }

        public String getDescLQty() {
            return descLQty;
        }

        public void setDescLQty(String descLQty) {
            this.descLQty = descLQty;
        }

        public String getTotalpcs() {
            return Totalpcs;
        }

        public void setTotalpcs(String totalpcs) {
            Totalpcs = totalpcs;
        }

        public String getItemCode() {
            return itemCode;
        }

        public void setItemCode(String itemCode) {
            this.itemCode = itemCode;
        }

        public String getCurrStkHUom() {
            return currStkHUom;
        }

        public void setCurrStkHUom(String currStkHUom) {
            this.currStkHUom = currStkHUom;
        }

        public String getCurrStkLUom() {
            return currStkLUom;
        }

        public void setCurrStkLUom(String currStkLUom) {
            this.currStkLUom = currStkLUom;
        }

        public String getCurrStkHUomQty() {
            return currStkHUomQty;
        }

        public void setCurrStkHUomQty(String currStkHUomQty) {
            this.currStkHUomQty = currStkHUomQty;
        }

        public String getCurrStkLUomQty() {
            return currStkLUomQty;
        }

        public void setCurrStkLUomQty(String currStkLUomQty) {
            this.currStkLUomQty = currStkLUomQty;
        }



        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }




}
